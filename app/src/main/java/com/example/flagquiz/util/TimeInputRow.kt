package com.example.flagquiz.util

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TimeInputRow(
    hours: String,
    minutes: String,
    seconds: String,
    onHoursChange: (String) -> Unit,
    onMinutesChange: (String) -> Unit,
    onSecondsChange: (String) -> Unit
) {


        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp)

        ) {
            // Hours section
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Hour", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(4.dp))
                TwoDigitBoxes(hours, onHoursChange)
            }

            Spacer(Modifier.width(12.dp))

            // Minutes section
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Minute", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(4.dp))
                TwoDigitBoxes(minutes, onMinutesChange)
            }

            Spacer(Modifier.width(12.dp))

            // Seconds section
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Second", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(4.dp))
                TwoDigitBoxes(seconds, onSecondsChange)
            }
        }





}

@Composable
fun TwoDigitBoxes(value: String, onValueChange: (String) -> Unit) {
    val currentValue = if (value.length == 2) value else value.padEnd(2, '0')

    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        // First digit box
        SingleDigitBox(
            digit = currentValue[0].toString(),
            onDigitChange = { newDigit ->
                if (newDigit.isNotEmpty()) {
                    onValueChange(newDigit + currentValue[1])
                }
            }
        )

        // Second digit box
        SingleDigitBox(
            digit = currentValue[1].toString(),
            onDigitChange = { newDigit ->
                if (newDigit.isNotEmpty()) {
                    onValueChange(currentValue[0] + newDigit)
                }
            }
        )
    }
}


@Composable
fun SingleDigitBox(
    digit: String,
    onDigitChange: (String) -> Unit
) {
    TextField(
        value = digit,
        onValueChange = { newValue ->
            // Only allow single digits
            if (newValue.isEmpty()) {
                onDigitChange("0") // Set to 0 when cleared
            } else if (newValue.last().isDigit()) {
                // Take only the last digit entered
                onDigitChange(newValue.last().toString())
            }
        },
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            textAlign = TextAlign.Center
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF5F5F5),
            unfocusedContainerColor = Color(0xFFF5F5F5),
            disabledContainerColor = Color.White,
            focusedIndicatorColor = Color.White,
            unfocusedIndicatorColor = Color.White,
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            cursorColor = Color.Black,
            focusedTrailingIconColor = Color.Gray,
            unfocusedTrailingIconColor = Color.Gray,
        ),
        modifier = Modifier.width(50.dp)
    )
}
// Usage

//@Composable
//fun TimeInputRow(
//    hours: String,
//    minutes: String,
//    seconds: String,
//    onHoursChange: (String) -> Unit,
//    onMinutesChange: (String) -> Unit,
//    onSecondsChange: (String) -> Unit
//) {
//    Row(
//        horizontalArrangement = Arrangement.Center,
//        verticalAlignment = Alignment.CenterVertically,
//        modifier = Modifier.fillMaxWidth()
//    ) {
//        TwoDigitInput("HH", hours, max = 23, onValueChange = onHoursChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(horizontal = 4.dp))
//        TwoDigitInput("MM", minutes, max = 59, onValueChange = onMinutesChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(horizontal = 4.dp))
//        TwoDigitInput("SS", seconds, max = 59, onValueChange = onSecondsChange)
//    }
//}


@Composable
fun DigitBox(digit: String) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .background(Color.White, RoundedCornerShape(4.dp))
            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = digit,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Black
        )
    }
}



//@Composable
//fun TimeInputRow(
//    hours: String,
//    minutes: String,
//    seconds: String,
//    onHoursChange: (String) -> Unit,
//    onMinutesChange: (String) -> Unit,
//    onSecondsChange: (String) -> Unit
//) {
//    Row(
//        horizontalArrangement = Arrangement.Center,
//        verticalAlignment = Alignment.CenterVertically,
//        modifier = Modifier.fillMaxWidth()
//    ) {
//        TwoDigitInput("HH", hours, max = 23, onValueChange = onHoursChange)
//      Spacer(modifier = Modifier.width(16.dp))
//        TwoDigitInput("MM", minutes, max = 59, onValueChange = onMinutesChange)
//        Spacer(modifier = Modifier.width(16.dp))
//        TwoDigitInput("SS", seconds, max = 59, onValueChange = onSecondsChange)
//    }
//}
//
//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    // Ensure we always have 2 digits, default to "00"
//    val displayValue = if (value.isEmpty()) "00" else value.padStart(2, '0')
//
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.width(80.dp)
//    ) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//
//        Spacer(Modifier.height(4.dp))
//
//        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//            // First digit box
//            SingleDigitInput(
//                currentDigit = displayValue[0].toString(),
//                onDigitEntered = { newDigit ->
//                    val newValue = newDigit + displayValue[1]
//                    val num = newValue.toIntOrNull() ?: 0
//                    if (num <= max) {
//                        onValueChange(newValue)
//                    }
//                }
//            )
//
//            // Second digit box
//            SingleDigitInput(
//                currentDigit = displayValue[1].toString(),
//                onDigitEntered = { newDigit ->
//                    val newValue = displayValue[0] + newDigit
//                    val num = newValue.toIntOrNull() ?: 0
//                    if (num <= max) {
//                        onValueChange(newValue)
//                    }
//                }
//            )
//        }
//    }
//}
//
//@Composable
//fun SingleDigitInput(
//    currentDigit: String,
//    onDigitEntered: (String) -> Unit
//) {
//    val focusRequester = remember { FocusRequester() }
//    var hasFocus by remember { mutableStateOf(false) }
//    var inputValue by remember { mutableStateOf(currentDigit) }
//
//    // Update inputValue when currentDigit changes from parent
//    LaunchedEffect(currentDigit) {
//        inputValue = currentDigit
//    }
//
//    Box(
//        modifier = Modifier
//            .size(40.dp)
//            .clickable { hasFocus = true }
//            .background(Color.White, RoundedCornerShape(4.dp))
//            .border(1.dp, if (hasFocus) Color.Blue else Color.Gray, RoundedCornerShape(4.dp)),
//        contentAlignment = Alignment.Center
//    ) {
//        BasicTextField(
//            value = if (hasFocus) inputValue else currentDigit,
//            onValueChange = { newValue ->
//                when {
//                    newValue.isEmpty() -> {
//                        // Clear the box - set to "0"
//                        inputValue = "0"
//                        onDigitEntered("0")
//                    }
//                    newValue.last().isDigit() -> {
//                        // Only take the last digit entered
//                        val digit = newValue.last().toString()
//                        inputValue = digit
//                        onDigitEntered(digit)
//
//                        // Auto-remove focus after input
//                        if (digit.isNotEmpty()) {
//                            hasFocus = false
//                        }
//                    }
//                    else -> {
//                        // Ignore non-digit input
//                    }
//                }
//            },
//            singleLine = true,
//            textStyle = MaterialTheme.typography.bodyLarge.copy(
//                textAlign = TextAlign.Center,
//                color = Color.Black
//            ),
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            modifier = Modifier
//                .focusRequester(focusRequester)
//                .fillMaxSize()
//                .padding(8.dp)
//                .onFocusChanged { focusState ->
//                    hasFocus = focusState.isFocused
//                    if (focusState.isFocused) {
//                        // When focused, clear the box for new input
//                        inputValue = ""
//                    } else {
//                        // When losing focus, reset to current digit if empty
//                        if (inputValue.isEmpty()) {
//                            inputValue = currentDigit
//                        }
//                    }
//                }
//        )
//    }
//
//    // Request focus when needed
//    LaunchedEffect(hasFocus) {
//        if (hasFocus) {
//            focusRequester.requestFocus()
//        }
//    }
//}



//@Composable
//fun TimeInputRow(
//    hours: String,
//    minutes: String,
//    seconds: String,
//    onHoursChange: (String) -> Unit,
//    onMinutesChange: (String) -> Unit,
//    onSecondsChange: (String) -> Unit
//) {
//    Row(
//        horizontalArrangement = Arrangement.Center,
//        verticalAlignment = Alignment.CenterVertically,
//        modifier = Modifier.fillMaxWidth()
//            .padding(16.dp)
//
//    ) {
//        TwoDigitInput("HH", hours, max = 23, onValueChange = onHoursChange)
//
//        Spacer(Modifier.width(16.dp))
//        TwoDigitInput("MM", minutes, max = 59, onValueChange = onMinutesChange)
//
//        Spacer(Modifier.width(16.dp))
//        TwoDigitInput("SS", seconds, max = 59, onValueChange = onSecondsChange)
//    }
//}
//
//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//
//        Spacer(Modifier.height(4.dp))
//
//        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//            // First digit input
//            SingleDigitInput(
//                digit = value.getOrNull(0)?.toString() ?: "",
//                onDigitChange = { newDigit ->
//                    if (value.length >= 2) {
//                        // Replace first digit
//                        onValueChange(newDigit + value[1])
//                    } else if (value.length == 1) {
//                        // Add as first digit
//                        onValueChange(newDigit + value)
//                    } else {
//                        // First digit entry
//                        onValueChange(newDigit)
//                    }
//                },
//                onBackspace = {
//                    if (value.isNotEmpty()) {
//                        onValueChange(value.dropLast(1))
//                    }
//                }
//            )
//
//            // Second digit input
//            SingleDigitInput(
//                digit = value.getOrNull(1)?.toString() ?: "",
//                onDigitChange = { newDigit ->
//                    if (value.length >= 2) {
//                        // Replace second digit
//                        onValueChange(value[0] + newDigit)
//                    } else if (value.length == 1) {
//                        // Add as second digit
//                        onValueChange(value + newDigit)
//                    } else {
//                        // First digit is empty, so start with second digit
//                        onValueChange(newDigit)
//                    }
//                },
//                onBackspace = {
//                    if (value.length == 2) {
//                        // Remove second digit
//                        onValueChange(value[0].toString())
//                    } else if (value.length == 1) {
//                        // Clear completely
//                        onValueChange("")
//                    }
//                }
//            )
//        }
//    }
//}
//
//@Composable
//fun SingleDigitInput(
//    digit: String,
//    onDigitChange: (String) -> Unit,
//    onBackspace: () -> Unit
//) {
//    val focusRequester = remember { FocusRequester() }
//    var hasFocus by remember { mutableStateOf(false) }
//
//    Box(
//        modifier = Modifier
//            .size(40.dp)
//            .clickable { hasFocus = true }
//            .background(Color.White, RoundedCornerShape(4.dp))
//            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
//        contentAlignment = Alignment.Center
//    ) {
//        // Actual TextField that's visible and functional
//        BasicTextField(
//            value = digit,
//            onValueChange = { newValue ->
//                when {
//                    newValue.isEmpty() -> {
//                        // Backspace or clear
//                        onBackspace()
//                    }
//                    newValue.last().isDigit() -> {
//                        // Digit entered
//                        onDigitChange(newValue.last().toString())
//                    }
//                    else -> {
//                        // Invalid input, ignore
//                    }
//                }
//            },
//            singleLine = true,
//            textStyle = MaterialTheme.typography.bodyLarge.copy(
//                textAlign = TextAlign.Center,
//                color = Color.Black
//            ),
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            modifier = Modifier
//                .focusRequester(focusRequester)
//                .fillMaxSize()
//                .padding(8.dp)
//                .onFocusChanged { focusState ->
//                    hasFocus = focusState.isFocused
//                }
//        )
//
//        // Visual border when focused
//        if (hasFocus) {
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .border(2.dp, Color.Blue, RoundedCornerShape(4.dp))
//            )
//        }
//    }
//
//    // Request focus when needed
//    LaunchedEffect(hasFocus) {
//        if (hasFocus) {
//            focusRequester.requestFocus()
//            // Select all text when focused for easy replacement
//            // This is handled automatically by BasicTextField
//        }
//    }
//}
//@Composable
//fun TimeInputRow(
//    hours: String,
//    minutes: String,
//    seconds: String,
//    onHoursChange: (String) -> Unit,
//    onMinutesChange: (String) -> Unit,
//    onSecondsChange: (String) -> Unit
//) {
//    Row(
//        horizontalArrangement = Arrangement.spacedBy(8.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        TwoDigitInput("HH", hours, max = 23, onValueChange = onHoursChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge)
//        TwoDigitInput("MM", minutes, max = 59, onValueChange = onMinutesChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge)
//        TwoDigitInput("SS", seconds, max = 59, onValueChange = onSecondsChange)
//    }
//}

//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    val focusRequester = remember { FocusRequester() }
//    val localFocusManager = LocalFocusManager.current
//    var hasFocus by remember { mutableStateOf(false) }
//
//    // Ensure we always show 2 digits
//    val displayValue = if (hasFocus) value.padEnd(2, ' ') else value.padStart(2, '0')
//    val formatted = displayValue.take(2)
//
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.width(70.dp)
//    ) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//
//        Spacer(Modifier.height(4.dp))
//
//        Box(
//            modifier = Modifier
//                .clickable {
//                    hasFocus = true
//                }
//        ) {
//            // Visible but styled TextField that looks like digit boxes
//            BasicTextField(
//                value = value,
//                onValueChange = { newText ->
//                    if (newText.all { it.isDigit() } && newText.length <= 2) {
//                        val num = newText.toIntOrNull() ?: 0
//                        if (num in 0..max) {
//                            onValueChange(newText)
//                            // Auto-advance when 2 digits are entered
//                            if (newText.length == 2) {
//                                localFocusManager.clearFocus()
//                                hasFocus = false
//                            }
//                        }
//                    }
//                },
//                singleLine = true,
//                modifier = Modifier
//                    .focusRequester(focusRequester)
//                    .width(70.dp)
//                    .height(40.dp)
//                    .onFocusChanged { focusState ->
//                        hasFocus = focusState.isFocused
//                        if (!focusState.isFocused && value.length < 2) {
//                            // Pad with leading zero when losing focus
//                            if (value.isNotEmpty()) {
//                                onValueChange(value.padStart(2, '0'))
//                            }
//                        }
//                    },
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                textStyle = LocalTextStyle.current.copy(
//                    textAlign = TextAlign.Center,
//                    color = Color.Transparent // Hide the actual text
//                ),
//                decorationBox = { innerTextField ->
//                    // Custom visual representation
//                    Box(
//                        modifier = Modifier.fillMaxSize(),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        // Show the digit boxes as visual representation
//                        Row(
//                            horizontalArrangement = Arrangement.spacedBy(4.dp)
//                        ) {
//                            formatted.forEachIndexed { index, char ->
//                                val digit = if (char == ' ') "" else char.toString()
//                                val isActive = hasFocus && index == value.length
//
//                                DigitBox(
//                                    digit = digit,
//                                    isActive = isActive
//                                )
//                            }
//                        }
//                        innerTextField() // This renders the transparent text field
//                    }
//                }
//            )
//        }
//    }
//
//    // Request focus when needed
//    LaunchedEffect(hasFocus) {
//        if (hasFocus) {
//            focusRequester.requestFocus()
//        }
//    }
//}
//
//@Composable
//fun DigitBox(digit: String, isActive: Boolean = false) {
//    Box(
//        modifier = Modifier
//            .size(32.dp)
//            .background(
//                if (isActive) Color.LightGray else Color.White,
//                RoundedCornerShape(4.dp)
//            )
//            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
//        contentAlignment = Alignment.Center
//    ) {
//        Text(
//            text = if (digit.isEmpty()) "" else digit,
//            style = MaterialTheme.typography.bodyLarge,
//            color = Color.Black
//        )
//    }
//}
//@Composable
//fun TimeInputRow(
//    hours: String,
//    minutes: String,
//    seconds: String,
//    onHoursChange: (String) -> Unit,
//    onMinutesChange: (String) -> Unit,
//    onSecondsChange: (String) -> Unit
//) {
//    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
//        TwoDigitInput("HH", hours, max = 23, onValueChange = onHoursChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge)
//        TwoDigitInput("MM", minutes, max = 59, onValueChange = onMinutesChange)
//        Text(":", style = MaterialTheme.typography.bodyLarge)
//        TwoDigitInput("SS", seconds, max = 59, onValueChange = onSecondsChange)
//    }
//}
//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    val focusRequester = remember { FocusRequester() }
//    val formatted = value.padStart(2, '0').take(2)
//    var shouldRequestFocus by remember { mutableStateOf(false) }
//
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.width(70.dp) // Slightly wider for better spacing
//    ) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//
//        Spacer(Modifier.height(4.dp))
//
//        // Fixed size container for the input
//        Box(
//            modifier = Modifier
//                .size(70.dp, 40.dp)
//                .clickable { shouldRequestFocus = true },
//            contentAlignment = Alignment.Center
//        ) {
//            BasicTextField(
//                value = formatted,
//                onValueChange = { newText ->
//                    if (newText.all { it.isDigit() } && newText.length <= 2) {
//                        val num = newText.toIntOrNull() ?: 0
//                        if (num in 0..max) onValueChange(newText)
//                    }
//                },
//                singleLine = true,
//                modifier = Modifier
//                    .focusRequester(focusRequester)
//                    .size(70.dp, 40.dp)
//                    .alpha(0.001f),
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                textStyle = LocalTextStyle.current.copy(
//                    textAlign = TextAlign.Center
//                )
//            )
//
//            // Visual digits
//            Row(
//                horizontalArrangement = Arrangement.Center,
//                modifier = Modifier.fillMaxSize()
//            ) {
//                formatted.forEach { digit ->
//                    DigitBox(digit.toString())
//                }
//            }
//        }
//    }
//
//    LaunchedEffect(shouldRequestFocus) {
//        if (shouldRequestFocus) {
//            focusRequester.requestFocus()
//            shouldRequestFocus = false
//        }
//    }
//}
//
//@Composable
//fun DigitBox(digit: String) {
//    Box(
//        modifier = Modifier
//            .size(32.dp)
//            .background(Color.White, RoundedCornerShape(4.dp))
//            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
//        contentAlignment = Alignment.Center
//    ) {
//        Text(
//            text = digit,
//            style = MaterialTheme.typography.bodyLarge,
//            color = Color.Black
//        )
//    }
//}
//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    val focusRequester = remember { FocusRequester() }
//    val formatted = value.padStart(2, '0').take(2)
//
//    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//
//        Spacer(Modifier.height(4.dp))
//
//        Box(
//            modifier = Modifier
//                .clickable { focusRequester.requestFocus() } // Makes whole box clickable
//        ) {
//            // Hidden TextField to receive input
//            BasicTextField(
//                value = formatted,
//                onValueChange = { newText ->
//                    if (newText.all { it.isDigit() } && newText.length <= 2) {
//                        val num = newText.toIntOrNull() ?: 0
//                        if (num in 0..max) onValueChange(newText)
//                    }
//                },
//                singleLine = true,
//                modifier = Modifier
//                    .focusRequester(focusRequester)
//                    .size(0.dp) // Hidden but still functional
//                    .alpha(0f),
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
//            )
//
//            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//                // Show input as digit boxes
//                formatted.forEach { digit ->
//                    DigitBox(digit.toString())
//                }
//            }
//        }
//    }
//}
//


//@Composable
//fun TwoDigitInput(
//    label: String,
//    value: String,
//    max: Int,
//    onValueChange: (String) -> Unit
//) {
//    val formatted = value.padStart(2, '0').take(2)
//
//    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//        Text(
//            text = label,
//            style = MaterialTheme.typography.labelMedium,
//            color = Color.Black
//        )
//        Spacer(Modifier.height(4.dp))
//
//        BasicTextField(
//            value = formatted,
//            onValueChange = { newText ->
//                if (newText.all { it.isDigit() } && newText.length <= 2) {
//                    val num = newText.toIntOrNull() ?: 0
//                    if (num in 0..max) onValueChange(newText)
//                }
//            },
//            singleLine = true,
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            decorationBox = { innerTextField ->
//                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//                    // Draw each digit box
//                    formatted.forEach { digit ->
//                        DigitBox(digit.toString())
//                    }
//                    // 👇 This ensures the text field still processes input
//                    innerTextField()
//                }
//            }
//        )
//    }
//}
//
