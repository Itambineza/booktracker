package com.rine044.rine16book.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit,
    onSignIn: () -> Unit
) {
    // Light blue gradient background like your Figma
    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFE8F2FF),
            Color(0xFFF7FAFF)
        )
    )

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Top section: logo + title + subtitle
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Logo box (you can replace this with an Image later)
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .background(
                                color = Color(0xFF1663FF),
                                shape = RoundedCornerShape(28.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📘",
                            fontSize = 40.sp
                        )
                    }

                    Text(
                        text = "BookTracker",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.SemiBold
                        )
                    )

                    Text(
                        text = "Your personal reading companion. Track, discover, and share your reading journey.",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Middle section: feature rows
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FeatureRow(
                        iconColor = Color(0xFFDEE7FF),
                        iconEmoji = "🎯",
                        title = "Track Your Progress",
                        description = "Monitor your reading journey with detailed statistics and insights."
                    )
                    FeatureRow(
                        iconColor = Color(0xFFDFFFEF),
                        iconEmoji = "📈",
                        title = "Personalized Recommendations",
                        description = "Discover new books tailored to your reading preferences."
                    )
                    FeatureRow(
                        iconColor = Color(0xFFF3E2FF),
                        iconEmoji = "👥",
                        title = "Join Book Clubs",
                        description = "Connect with fellow readers and share your thoughts."
                    )
                }

                // Bottom section: button + sign-in link
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = onGetStarted,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(26.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1663FF),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = "Get Started",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    // "Already have an account? Sign in"
                    val annotated = buildAnnotatedString {
                        append("Already have an account? ")
                        pushStringAnnotation(
                            tag = "SIGN_IN",
                            annotation = "sign_in"
                        )
                        withStyle(
                            SpanStyle(
                                color = Color(0xFF1663FF),
                                fontWeight = FontWeight.SemiBold
                            )
                        ) {
                            append("Sign in")
                        }
                        pop()
                    }

                    Text(
                        text = annotated,
                        modifier = Modifier.clickable { onSignIn() },
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureRow(
    iconColor: Color,
    iconEmoji: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(
                    color = iconColor,
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(text = iconEmoji, fontSize = 22.sp)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}
