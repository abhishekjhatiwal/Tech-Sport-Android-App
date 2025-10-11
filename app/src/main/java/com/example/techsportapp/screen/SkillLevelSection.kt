package com.example.techsportapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techsportapp.model.Skill
import com.example.techsportapp.model.SkillLevel
import com.example.techsportapp.ui.theme.AdvancedColor
import com.example.techsportapp.ui.theme.BasicColor
import com.example.techsportapp.ui.theme.IntermediateColor

/**
 * Skill Level Section Component
 * Displays a horizontal scrollable list of skills for a specific level
 */

@Composable
fun SkillLevelSection(
    level: SkillLevel,
    skills: List<Skill>,
    onSkillClick: (Skill) -> Unit,
    modifier: Modifier = Modifier
) {
    val levelColor = getLevelColor(level)
    val levelIcon = getLevelIcon(level)

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Level Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Container
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = levelColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = levelIcon,
                    contentDescription = level.displayName,
                    tint = levelColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Level Name
            Text(
                text = level.displayName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = levelColor
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Skills Count Badge
            Box(
                modifier = Modifier
                    .background(
                        color = levelColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${skills.size} skills",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = levelColor
                )
            }
        }

        // Horizontal Scrolling Skills List
        LazyRow(
            modifier = Modifier.height(200.dp),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = skills,
                key = { it.id }
            ) { skill ->
                SkillCard(
                    skill = skill,
                    levelColor = levelColor,
                    onClick = { onSkillClick(skill) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun getLevelColor(level: SkillLevel): Color {
    return when (level) {
        SkillLevel.BASIC -> BasicColor
        SkillLevel.INTERMEDIATE -> IntermediateColor
        SkillLevel.ADVANCED -> AdvancedColor
    }
}

@Composable
private fun getLevelIcon(level: SkillLevel): ImageVector {
    return when (level) {
        SkillLevel.BASIC -> Icons.Default.PlayCircleOutline
        SkillLevel.INTERMEDIATE -> Icons.AutoMirrored.Filled.TrendingUp
        SkillLevel.ADVANCED -> Icons.Default.EmojiEvents
    }
}


















































































/*
@Composable
fun SkillLevelSection(
    level: SkillLevel,
    skills: List<Skill>,
    onSkillClick: (Skill) -> Unit,
    modifier: Modifier = Modifier
) {
    val levelColor = getLevelColor(level)
    val levelIcon = getLevelIcon(level)

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Level Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Container
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = levelColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = levelIcon,
                    contentDescription = level.displayName,
                    tint = levelColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Level Name
            Text(
                text = level.displayName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = levelColor
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Skills Count Badge
            Box(
                modifier = Modifier
                    .background(
                        color = levelColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${skills.size} skills",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = levelColor
                )
            }
        }

        // Horizontal Scrolling Skills List
        LazyRow(
            modifier = Modifier.height(200.dp),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = skills,
                key = { it.id }
            ) { skill ->
                SkillCard(
                    skill = skill,
                    levelColor = levelColor,
                    onClick = { onSkillClick(skill) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

/** Skill Card Composable */

@Composable
fun SkillCard(
    skill: Skill,
    levelColor: Color,
    onClick: () -> Unit
) {
//    val interactionSource = rememberRippleInteractionSource()
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = Modifier
            .size(140.dp, 180.dp)
            .background(
                color = levelColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            )
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = skill.name,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = levelColor
        )
    }
}


/** Returns color for each skill level */
@Composable
private fun getLevelColor(level: SkillLevel): Color {
    return when (level) {
        SkillLevel.BASIC -> BasicColor
        SkillLevel.INTERMEDIATE -> IntermediateColor
        SkillLevel.ADVANCED -> AdvancedColor
    }
}

/** Returns icon for each skill level */
@Composable
private fun getLevelIcon(level: SkillLevel): ImageVector {
    return when (level) {
        SkillLevel.BASIC -> Icons.Default.PlayCircleOutline
        SkillLevel.INTERMEDIATE -> Icons.AutoMirrored.Filled.TrendingUp
        SkillLevel.ADVANCED -> Icons.Default.EmojiEvents
    }
}


 */