package com.example.task4.presentation.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.task4.data.model.Todo

@Composable
fun TodoItem(
    todo: Todo,
    completedTaskColor: String,
    onToggle: (Todo) -> Unit,
    onClick: (Todo) -> Unit
) {
    val backgroundColor = if (todo.isCompleted) {
        Color(android.graphics.Color.parseColor(completedTaskColor))
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    val textColor = if (todo.isCompleted) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .background(backgroundColor, shape = MaterialTheme.shapes.medium)
            .clickable { onClick(todo) }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = todo.isCompleted,
            onCheckedChange = { onToggle(todo) },
            modifier = Modifier.padding(end = 12.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .clickable { onClick(todo) }
        ) {
            Text(
                text = todo.title,
                style = MaterialTheme.typography.bodyLarge,
                color = textColor,
                textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (todo.description.isNotEmpty()) {
                Text(
                    text = todo.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = textColor.copy(alpha = 0.7f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}