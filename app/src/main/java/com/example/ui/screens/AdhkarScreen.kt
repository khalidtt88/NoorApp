package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.NightlightRound
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DhikrCategory
import com.example.model.DhikrItem
import com.example.model.TasbihPreset
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldDeepest
import com.example.ui.theme.GoldBright
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AdhkarScreen(
    selectedCategory: DhikrCategory,
    adhkarItems: List<DhikrItem>,
    dhikrCounts: Map<String, Int>,
    tasbihPresets: List<TasbihPreset>,
    selectedPreset: TasbihPreset,
    tasbihCount: Int,
    tasbihTarget: Int?,
    tasbihRounds: Int,
    onCategorySelected: (DhikrCategory) -> Unit,
    onTasbihIncrement: () -> Unit,
    onTasbihReset: () -> Unit,
    onTasbihPresetSelected: (TasbihPreset) -> Unit,
    onTasbihTargetSelected: (Int?) -> Unit,
    onDhikrItemTapped: (DhikrItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text(
                        text = stringResource(R.string.adhkar_subtitle_arabic),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = stringResource(R.string.adhkar_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            item {
                TasbihCounterCard(
                    presets = tasbihPresets,
                    selectedPreset = selectedPreset,
                    count = tasbihCount,
                    target = tasbihTarget,
                    rounds = tasbihRounds,
                    onIncrement = onTasbihIncrement,
                    onReset = onTasbihReset,
                    onPresetSelected = onTasbihPresetSelected,
                    onTargetSelected = onTasbihTargetSelected
                )
            }

            item {
                // Morning / Evening Segmented Toggle
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        CategoryToggleButton(
                            label = stringResource(R.string.adhkar_morning_tab),
                            icon = Icons.Outlined.WbSunny,
                            selected = selectedCategory == DhikrCategory.MORNING,
                            onClick = { onCategorySelected(DhikrCategory.MORNING) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("adhkar_morning_tab")
                        )
                        CategoryToggleButton(
                            label = stringResource(R.string.adhkar_evening_tab),
                            icon = Icons.Outlined.NightlightRound,
                            selected = selectedCategory == DhikrCategory.EVENING,
                            onClick = { onCategorySelected(DhikrCategory.EVENING) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("adhkar_evening_tab")
                        )
                    }
                }
            }

            items(adhkarItems, key = { it.id }) { item ->
                val currentCount = dhikrCounts[item.id] ?: 0
                DhikrItemCard(
                    item = item,
                    currentCount = currentCount,
                    onTap = { onDhikrItemTapped(item) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun TasbihCounterCard(
    presets: List<TasbihPreset>,
    selectedPreset: TasbihPreset,
    count: Int,
    target: Int?,
    rounds: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onPresetSelected: (TasbihPreset) -> Unit,
    onTargetSelected: (Int?) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val progressTarget = when {
        target == null || target <= 0 -> ((count % 33) / 33f)
        else -> (count.toFloat() / target.toFloat()).coerceIn(0f, 1f)
    }
    val animatedProgress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = spring(stiffness = 380f),
        label = "tasbih_progress"
    )

    Surface(
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(1.2.dp, GoldBright.copy(alpha = 0.7f)),
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(EmeraldDeepest, EmeraldDark)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.adhkar_tasbih_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = GoldBright
                        )
                        if (rounds > 0) {
                            Text(
                                text = stringResource(R.string.adhkar_tasbih_rounds_format, rounds),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.75f)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf(33, 99, null).forEach { option ->
                            val isSelected = target == option
                            Surface(
                                onClick = { onTargetSelected(option) },
                                shape = CircleShape,
                                color = if (isSelected) GoldBright else Color.White.copy(alpha = 0.12f),
                                modifier = Modifier.testTag("tasbih_target_${option ?: "unlimited"}")
                            ) {
                                Text(
                                    text = option?.toString() ?: stringResource(R.string.adhkar_tasbih_unlimited),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isSelected) EmeraldDeepest else Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }

                        IconButton(
                            onClick = onReset,
                            modifier = Modifier.testTag("tasbih_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = stringResource(R.string.adhkar_tasbih_reset),
                                tint = GoldBright
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Preset Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    presets.forEach { preset ->
                        val selected = preset.id == selectedPreset.id
                        FilterChip(
                            selected = selected,
                            onClick = { onPresetSelected(preset) },
                            label = {
                                Text(
                                    text = preset.label,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = Color.White.copy(alpha = 0.08f),
                                labelColor = Color.White.copy(alpha = 0.85f),
                                selectedContainerColor = GoldBright.copy(alpha = 0.25f),
                                selectedLabelColor = GoldBright
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = Color.White.copy(alpha = 0.2f),
                                selectedBorderColor = GoldBright
                            ),
                            modifier = Modifier.testTag("tasbih_preset_${preset.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Interactive Tactile Tasbih Ring
                Box(
                    modifier = Modifier
                        .size(164.dp)
                        .clip(CircleShape)
                        .clickable {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onIncrement()
                        }
                        .testTag("tasbih_tap_circle"),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 10.dp.toPx()
                        val padding = strokeWidth / 2f + 6.dp.toPx()
                        val arcSize = Size(size.width - padding * 2, size.height - padding * 2)
                        val topLeft = Offset(padding, padding)

                        // Subtle bead dots around circumference
                        val radius = arcSize.width / 2f
                        val centerX = size.width / 2f
                        val centerY = size.height / 2f
                        for (i in 0 until 33) {
                            val angleRad = Math.toRadians((i * (360.0 / 33.0)) - 90.0)
                            val dotX = centerX + (radius * cos(angleRad)).toFloat()
                            val dotY = centerY + (radius * sin(angleRad)).toFloat()
                            drawCircle(
                                color = Color.White.copy(alpha = 0.16f),
                                radius = 2.dp.toPx(),
                                center = Offset(dotX, dotY)
                            )
                        }

                        drawArc(
                            color = Color.White.copy(alpha = 0.14f),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )

                        drawArc(
                            color = GoldBright,
                            startAngle = -90f,
                            sweepAngle = 360f * animatedProgress,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = selectedPreset.arabic,
                            style = MaterialTheme.typography.bodyMedium,
                            color = GoldBright,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = count.toString(),
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (target != null) "/ $target" else stringResource(R.string.adhkar_tasbih_unlimited),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.72f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = stringResource(R.string.adhkar_tasbih_tap_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.75f)
                )
            }
        }
    }
}

@Composable
private fun CategoryToggleButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
        modifier = modifier.height(48.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) GoldBright else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DhikrItemCard(
    item: DhikrItem,
    currentCount: Int,
    onTap: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val isDone = currentCount >= item.targetCount

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = if (isDone) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = if (isDone) 1.5.dp else 1.dp,
            color = if (isDone) GoldBright else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        ),
        tonalElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onTap()
            }
            .testTag("adhkar_card_${item.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )

                Surface(
                    shape = CircleShape,
                    color = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                    border = BorderStroke(1.dp, GoldBright.copy(alpha = 0.7f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (isDone) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = stringResource(R.string.adhkar_completed),
                                tint = GoldBright,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(
                            text = "$currentCount / ${stringResource(R.string.adhkar_repeat_format, item.targetCount)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isDone) GoldBright else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            Text(
                text = item.arabicText,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            if (item.transliteration.isNotBlank()) {
                Text(
                    text = item.transliteration,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            if (item.translation.isNotBlank()) {
                Text(
                    text = item.translation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
