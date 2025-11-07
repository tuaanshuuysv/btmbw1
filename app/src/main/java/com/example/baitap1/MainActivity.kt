package com.example.baitap1

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText
    private lateinit var editTextArrayInput: EditText
    private lateinit var textViewResult: TextView
    private lateinit var buttonProcess: Button
    private lateinit var buttonTestArray: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListeners()
        showWelcomeMessage()
    }

    private fun initViews() {
        editTextInput = findViewById(R.id.editTextInput)
        editTextArrayInput = findViewById(R.id.editTextArrayInput)
        textViewResult = findViewById(R.id.textViewResult)
        buttonProcess = findViewById(R.id.buttonProcess)
        buttonTestArray = findViewById(R.id.buttonTestArray)
    }

    private fun setupClickListeners() {
        buttonProcess.setOnClickListener { processString() }
        buttonTestArray.setOnClickListener { testArrayNumbers() }
    }

    private fun showWelcomeMessage() {
        Toast.makeText(this, "🎉 Chào mừng Tuấn Huy đến với Bài tập 01!", Toast.LENGTH_LONG).show()
        Log.d("BAITAP01", "=== ỨNG DỤNG KHỞI ĐỘNG ===")
        Log.d("BAITAP01", "Sinh viên: Tuấn Huy")
        Log.d("BAITAP01", "MSSV: 2024001")
    }

    private fun processString() {
        val inputString = editTextInput.text.toString().trim()

        if (inputString.isEmpty()) {
            Toast.makeText(this, "⚠️ Hãy nhập chuỗi!", Toast.LENGTH_SHORT).show()
            return
        }

        val reversedString = reverseWordsInString(inputString.uppercase())
        val result = "🔤 Chuỗi gốc: $inputString\n\n🔄 Đảo ngược: $reversedString"
        textViewResult.text = result

        Toast.makeText(this, "✅ Kết quả: $reversedString", Toast.LENGTH_LONG).show()

        Log.d("STRING_PROCESS", "Input: $inputString")
        Log.d("STRING_PROCESS", "Output: $reversedString")
    }

    private fun reverseWordsInString(str: String): String {
        val words = str.trim().split("\\s+".toRegex())
        return words.reversed().joinToString(" ")
    }

    private fun testArrayNumbers() {
        val arrayInput = editTextArrayInput.text.toString().trim()

        if (arrayInput.isEmpty()) {
            Toast.makeText(this, "⚠️ Hãy nhập mảng số!", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val numbers = arrayInput.split(",").map { it.trim().toInt() }
            val evenNumbers = numbers.filter { it % 2 == 0 }
            val oddNumbers = numbers.filter { it % 2 != 0 }

            val result = """
                🔢 Mảng gốc: $numbers
                
                ➡️ Số chẵn: $evenNumbers
                
                ➡️ Số lẻ: $oddNumbers
            """.trimIndent()

            textViewResult.text = result

            Log.d("ARRAY_TEST", "Mảng gốc: $numbers")
            Log.d("ARRAY_TEST", "Số chẵn: $evenNumbers")
            Log.d("ARRAY_TEST", "Số lẻ: $oddNumbers")

            Toast.makeText(this, "✅ Phân loại thành công!", Toast.LENGTH_SHORT).show()

        } catch (e: NumberFormatException) {
            textViewResult.text = "❌ Lỗi: Định dạng số không hợp lệ!\nVí dụ: 1,2,3,4,5"
            Toast.makeText(this, "❌ Định dạng sai!", Toast.LENGTH_SHORT).show()
        }
    }
}