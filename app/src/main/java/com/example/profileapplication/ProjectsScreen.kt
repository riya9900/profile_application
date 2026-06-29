package com.example.profileapplication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.Blue
import com.example.profileapplication.ui.theme.white
import com.example.profileapplication.ui.theme.LightGreen
import com.example.profileapplication.ui.theme.LightAmber
import com.example.profileapplication.ui.theme.greenText
import com.example.profileapplication.ui.theme.amberText
import com.example.profileapplication.ui.theme.lightGray3

data class ProjectData(
    val name: String,
    val techStack: String,
    val description: String,
    val completed: Boolean
)

val ProjectList = listOf(
    ProjectData(
        name = "CGPA Calculator",
        techStack = "Kotlin, Jetpack Compose",
        description = "An app to calculate CGPA based on course credits and grades.",
        completed = true
    ),
    ProjectData(
        name = "WishList App",
        techStack = "Kotlin, Firebase, Material Design",
        description = "An app to create and manage your wishlist with cloud synchronization.",
        completed = true
    ),
    ProjectData(
        name = "Portfolio App",
        techStack = "Jetpack Compose, Room Database",
        description = "A portfolio management app to showcase your projects and skills.",
        completed = false
    ),
    ProjectData(
        name = "E-commerce App",
        techStack = "Kotlin, Retrofit, MVVM",
        description = "An online shopping app with product catalog and cart functionality.",
        completed = false
    )
)

@Composable
fun ProjectsScreen() {
    var selectedCategoryInParent by remember { mutableStateOf("Completed") }
    var projects by remember { mutableStateOf(ProjectList) }
    var showAddDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Profile header shows John Doe for Projects screen
        ProfileHeader(name = "Riya Kumari ", role = "Android Developer")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            ProjectCategoryTabs(
                selectedCategoryInChild = selectedCategoryInParent,
                selectedCategoryInParent = { sentCategory ->
                    selectedCategoryInParent = sentCategory
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            val filteredProjects = projects.filter {
                if (selectedCategoryInParent == "Completed") {
                    it.completed
                } else {
                    !it.completed
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredProjects) { project ->
                    ProjectCard(project = project)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { showAddDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("+ Add New Project", color = Color.White, fontSize = 16.sp)
            }
        }
    }

    if (showAddDialog) {
        AddProjectDialog(
            onDismiss = { showAddDialog = false },
            onAddProject = { name, tech, desc ->
                val newProject = ProjectData(
                    name = name,
                    techStack = tech,
                    description = desc,
                    completed = selectedCategoryInParent == "Completed"
                )
                projects = projects + newProject
                showAddDialog = false
            }
        )
    }
}

@Suppress("DEPRECATION")
@Composable
fun ProjectCategoryTabs(
    selectedCategoryInChild: String,
    selectedCategoryInParent: (String) -> Unit
) {
    TabRow(
        selectedTabIndex = if (selectedCategoryInChild == "Completed") 0 else 1,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        containerColor = white,
        contentColor = Blue
    ) {
        Tab(
            selected = selectedCategoryInChild == "Completed",
            onClick = { selectedCategoryInParent("Completed") },
            text = {
                Text(
                    text = "Completed",
                    color = if (selectedCategoryInChild == "Completed") Blue else Color.Gray,
                    fontWeight = if (selectedCategoryInChild == "Completed") FontWeight.Bold else FontWeight.Normal
                )
            }
        )

        Tab(
            selected = selectedCategoryInChild == "In Progress",
            onClick = { selectedCategoryInParent("In Progress") },
            text = {
                Text(
                    text = "In Progress",
                    color = if (selectedCategoryInChild == "In Progress") Blue else Color.Gray,
                    fontWeight = if (selectedCategoryInChild == "In Progress") FontWeight.Bold else FontWeight.Normal
                )
            }
        )
    }
}

@Composable
fun ProjectCard(project: ProjectData) {
    val backgroundColor = if (project.completed) LightGreen else LightAmber
    val statusTextColor = if (project.completed) greenText else amberText

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = project.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (project.completed) "Completed" else "In Progress",
                        fontSize = 14.sp,
                        color = statusTextColor
                    )
                }

                IconButton(
                    onClick = { expanded = !expanded }
                ) {
                    Icon(
                        imageVector = if (expanded)
                            Icons.Default.KeyboardArrowUp
                        else
                            Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = Color.Black
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(animationSpec = tween(200)),
                exit = shrinkVertically(animationSpec = tween(200))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    HorizontalDivider(color = lightGray3)

                    Spacer(modifier = Modifier.height(8.dp))

                    // Tech stack
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "Tech Stack: ",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = Color.Black
                        )
                        Text(
                            text = project.techStack,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "Description: ",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = Color.Black
                        )
                        Text(
                            text = project.description,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AddProjectDialog(
    onDismiss: () -> Unit,
    onAddProject: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var techStack by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Add New Project",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Project Name") },
                    placeholder = { Text("Project Name", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = techStack,
                    onValueChange = { techStack = it },
                    label = { Text("Tech Stack") },
                    placeholder = { Text("Tech Stack", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Project Description") },
                    placeholder = { Text("Project Description", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            }
        },
        confirmButton = {
            val isEnabled = name.isNotBlank() && techStack.isNotBlank() && description.isNotBlank()
            Button(
                onClick = {
                    onAddProject(name, techStack, description)
                },
                enabled = isEnabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Blue,
                    contentColor = Color.White,
                    disabledContainerColor = Color.LightGray,
                    disabledContentColor = Color.DarkGray
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Add Project")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(contentColor = Blue)
            ) {
                Text("Cancel")
            }
        },
        shape = RoundedCornerShape(16.dp),
        containerColor = Color.White
    )
}
