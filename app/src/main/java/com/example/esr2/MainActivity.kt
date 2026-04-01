package com.example.esr2

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.ActivityInfo
import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.esr2.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var capList = mutableListOf(
        "1", "2.2", "3.3", "4.7", "6.8", "8.2", "10", "22", "33", "47","68", "82", "100", "220", "330",
        "470","680","820", "1000", "2200", "3300", "4700","6800","8200")
    private var voltList = mutableListOf("10", "16", "25", "35", "50", "63", "100", "160", "250", "350", "450")
    private val cList1 = arrayOf("-", "-", "2.1", "2.4","4.5","4.5","8.5","9.5","8.7","8.5","3.6")
    private val cList2_2 = arrayOf("-", "-", "2.0", "2.4","4.5","4.5","2.3","4.0","6.1","4.2","3.6")
    private val cList3_3 = arrayOf("-", "-", "2.0", "2.3","4.7","4.5","2.2","3.1","4.6","1.6","3.5")
    private val cList4_7 = arrayOf("-", "-",   "2.0", "2.2","3.0","3.8","2.0","3.0","3.5","1.5","5.65")
    private val cList6_8 = arrayOf("-", "-",   "4.0", "2.2","2.5","3.0","2.0","2.5","3.0","1.4","5.65")
    private val cList8_2 = arrayOf("-", "8.0", "4.0", "2.2","2.0","2.0","2.0","1.8","2.0","1.3","6.0")
    private val cList10 = arrayOf( "-", "8.0", "5.3", "2.2","1.6","1.9","2.0","1.2","1.4","1.2","6.5")
    private val cList22 = arrayOf( "5.4", "3.6", "1.5", "1.5","0.8","0.9","1.5","1.1","0.7","1.1","1.5")
    private val cList33 = arrayOf( "4.6", "2.0", "1.2", "1.2","0.6","0.8","1.2","1.0","0.5","1.1","-")
    private val cList47 = arrayOf( "2.2", "1.0", "0.9", "0.7","0.5","0.6","0.7","0.5","0.4","1.1","-")
    private val cList68 = arrayOf("2.0", "0.9", "0.7", "0.5","0.4","0.5","0.5","0.4","0.3","1.0","-")
    private val cList82 = arrayOf("1.2", "0.8", "0.5", "0.4","0.35","0.5","0.3","0.4","0.3","-","-")
    private val cList100 = arrayOf("1.2", "0.7", "0.3", "0.3","0.3","0.4","0.15","0.3","0.2","-","-")
    private val cList220 = arrayOf("0.6", "0.3", "0.25", "0.2","0.2","0.1","0.1","0.2","0.2","-","-")
    private val cList330 = arrayOf("0.24", "0.2", "0.25", "0.1","0.2","0.1","0.1","0.1","0.2","-","-")
    private val cList470 = arrayOf("0.24", "0.18", "0.12", "0.1","0.1","0.1","0.1","0.1","0.15","-","-")
    private val cList680 = arrayOf("0.2", "0.17", "0.1", "0.1","0.1","0.1","0.1","0.1","0.15","-","-")
    private val cList820 = arrayOf("0.17", "0.16", "0.09", "0.1","0.1","0.1","0.1","0.1","0.15","-","-")
    private val cList1000 = arrayOf("0.12", "0.15", "0.08", "0.1","0.1","0.1","0.1","0.1","0.15","-","-")
    private val cList2200 = arrayOf("0.12", "0.14", "0.14", "0.1","0.1","0.1","0.1","0.1","0.1","-","-")
    private val cList3300 = arrayOf("0.12", "0.13", "0.12", "0.1","0.1","0.1","0.1","0.1","0.1","-","-")
    private val cList4700 = arrayOf("0.12", "0.12", "0.12", "0.1","0.1","0.1","0.1","0.1","0.1","-","-")
    private val cList6800 = arrayOf("0.12", "0.12", "0.11", "0.1","0.1","0.1","0.1","0.1","0.1","-","-")
    private val cList8200 = arrayOf("0.12", "0.12", "0.11", "0.1","0.1","0.1","0.1","0.1","0.1","-","-")

    private val zoneValue = arrayOf(
        "0.08","0.09","0.1","0.11","0.12","0.13","0.14","0.15","0.16","0.17",
        "0.18","0.2","0.24","0.25","0.3","0.35","0.4","0.5","0.6","0.7",
        "0.8","0.9","1.0","1.1","1.2","1.3","1.4","1.5","1.6","1.7",
        "1.8","1.9","2.0","2.1","2.2","2.3","2.4","2.5","3.0","3.1",
        "3.5","3.6","3.8","4.0","4.2","4.5","4.6","4.7","5.3","5.4",
        "5.65","6.0","6.1","6.5","8.0","8.5","8.7","9.5") //58
    private val zonePos = arrayOf(
        97,96,95,94,94,93,93,93,92,92,
        92,91,89,88,86,84,83,80,77,73,
        70,67,65,64,61,58,56,55,53,51,
        48,47,47,45,44,42,40,38,35,34,
        32,31,30,29,27,26,25,24,23,22,
        21,19,18,17,13,12,12,10)
    private var indexCap = 12
    private var indexVolt = 1

    private val speechLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!matches.isNullOrEmpty()) {
                processVoiceResult(matches[0])
            }
        }
    }
    private val arr = arrayOf(cList1,cList2_2,cList3_3,cList4_7,cList6_8,cList8_2,cList10,cList22,cList33,cList47,cList68,cList82,cList100,cList220,cList330,cList470,cList680,cList820,
        cList1000,cList2200,cList3300,cList4700,cList6800,cList8200)
    @SuppressLint("SetTextI18n")
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        this.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        binding.numberPickerCap.minValue = 0
        binding.numberPickerCap.maxValue = 23
        binding.numberPickerCap.textSize = 80F
        binding.numberPickerCap.textColor = Color.WHITE
        binding.numberPickerCap.displayedValues = capList.toTypedArray()
        binding.numberPickerCap.value = 12
        binding.tvCap.text = "${capList[12]}uF"

        binding.numberPickerCap.setOnValueChangedListener { picker, oldVal, newVal ->
            binding.tvCap.text = "${capList[newVal]}uF"
            indexCap = newVal
            showEsr(indexCap,indexVolt)
        }


        binding.numberPickerVolt.minValue = 0
        binding.numberPickerVolt.maxValue = 10
        binding.numberPickerVolt.textSize = 80F
        binding.numberPickerVolt.displayedValues = voltList.toTypedArray()
        binding.numberPickerVolt.value = 1
        binding.tvVolt.text = "${voltList[1]}V"
        binding.numberPickerVolt.textColor = Color.WHITE

        binding.numberPickerVolt.setOnValueChangedListener { picker, oldVal, newVal ->
            binding.tvVolt.text = "${voltList[newVal]}V"
            indexVolt = newVal
            showEsr(indexCap,indexVolt)
        }
        showEsr(indexCap,indexVolt)

        binding.fabMic.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ru-RU")
                putExtra(RecognizerIntent.EXTRA_PROMPT, "Скажите ёмкость и напряжение")
            }
            try {
                speechLauncher.launch(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Распознавание речи недоступно", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun processVoiceResult(text: String) {
        val lower = text.lowercase(Locale("ru"))
        Toast.makeText(this, "Распознано: $lower", Toast.LENGTH_LONG).show()

        val capValue = extractNumberBefore(lower, "(?:микрофарад\\S*|мкф)")
        val voltValue = extractNumberBefore(lower, "(?:вольт\\S*|в(?:\\s|$))")

        if (capValue != null) {
            val nearestCapIndex = findNearestIndex(capValue, capList)
            indexCap = nearestCapIndex
            binding.numberPickerCap.value = nearestCapIndex
            binding.tvCap.text = "${capList[nearestCapIndex]}uF"
        }

        if (voltValue != null) {
            val nearestVoltIndex = findNearestIndex(voltValue, voltList)
            indexVolt = nearestVoltIndex
            binding.numberPickerVolt.value = nearestVoltIndex
            binding.tvVolt.text = "${voltList[nearestVoltIndex]}V"
        }

        if (capValue != null || voltValue != null) {
            showEsr(indexCap, indexVolt)
        } else {
            Toast.makeText(this, "Не удалось распознать значения", Toast.LENGTH_SHORT).show()
        }
    }

    private val wordToNumber = mapOf(
        "ноль" to "0", "один" to "1", "одна" to "1", "одну" to "1",
        "два" to "2", "две" to "2", "три" to "3", "четыре" to "4",
        "пять" to "5", "шесть" to "6", "семь" to "7", "восемь" to "8",
        "девять" to "9", "десять" to "10", "одиннадцать" to "11",
        "двенадцать" to "12", "тринадцать" to "13", "четырнадцать" to "14",
        "пятнадцать" to "15", "шестнадцать" to "16", "семнадцать" to "17",
        "восемнадцать" to "18", "девятнадцать" to "19", "двадцать" to "20",
        "тридцать" to "30", "сорок" to "40", "пятьдесят" to "50",
        "шестьдесят" to "60", "семьдесят" to "70", "восемьдесят" to "80",
        "девяносто" to "90", "сто" to "100", "двести" to "200",
        "триста" to "300", "четыреста" to "400", "пятьсот" to "500",
        "шестьсот" to "600", "семьсот" to "700", "восемьсот" to "800",
        "девятьсот" to "900", "тысяча" to "1000", "тысячи" to "1000",
        "тысяч" to "1000"
    )

    private fun wordsToNumbers(text: String): String {
        var result = text
        // Сначала заменяем составные числа: "две тысячи двести" → 2*1000+200 = 2200
        // Обработка "X тысяч(а/и) Y"
        result = result.replace(Regex("""(\S+)\s+тысяч[аи]?\s+(\S+)""")) { m ->
            val thousands = wordToNumber[m.groupValues[1]]?.toIntOrNull()
            val remainder = wordToNumber[m.groupValues[2]]?.toIntOrNull()
            if (thousands != null && remainder != null) {
                (thousands * 1000 + remainder).toString()
            } else if (thousands != null) {
                (thousands * 1000).toString() + " " + m.groupValues[2]
            } else {
                m.value
            }
        }
        // Замена оставшихся одиночных слов-числительных
        for ((word, num) in wordToNumber) {
            result = result.replace(Regex("""(?<=\s|^)$word(?=\s|$)"""), num)
        }
        return result
    }

    private fun extractNumberBefore(text: String, keyword: String): Double? {
        // Слова-числительные → цифры
        var normalized = wordsToNumbers(text)
        // "4 и 7 микрофарад" → "4.7 микрофарад"
        normalized = normalized.replace(Regex("""(\d+)\s+и\s+(\d+)"""), "$1.$2")
        val regex = Regex("""(\d[\d\s.,]*\d|\d)\s*$keyword""")
        val match = regex.find(normalized)
        if (match != null) {
            val raw = match.groupValues[1].replace(" ", "").replace(",", ".")
            // "1.000" → 1000 (точка как разделитель тысяч, если после неё ровно 3 цифры)
            val cleaned = raw.replace(Regex("""\.(\d{3})(?!\d)"""), "$1")
            return cleaned.toDoubleOrNull()
        }
        return null
    }

    private fun findNearestIndex(value: Double, list: List<String>): Int {
        var bestIndex = 0
        var bestDiff = Double.MAX_VALUE
        for (i in list.indices) {
            val listVal = list[i].toDoubleOrNull() ?: continue
            val diff = kotlin.math.abs(value - listVal)
            if (diff < bestDiff) {
                bestDiff = diff
                bestIndex = i
            }
        }
        return bestIndex
    }

    @SuppressLint("SetTextI18n")
    private fun showEsr (ic:Int, iv:Int){
        val esrString = arr[ic][iv]
        val typeface = Typeface.createFromAsset(assets, "led_font4.ttf")
        binding.tvEsr.typeface = typeface
        binding.tvEsr.text = esrString
        if (esrString != "-") binding.tvEsr.text = "$esrString Ω"
        showScale(esrString)
    }

    private fun showScale(esrStr:String){
        var pbPos = 0
        for (i in zoneValue.indices) {
            if (zoneValue[i] == esrStr)  pbPos = zonePos[i]
        }
        //Log.d("MyLog", "esrStr=$esrStr  pbPos=$pbPos"  )
        binding.pBar.progress = pbPos
    }

}