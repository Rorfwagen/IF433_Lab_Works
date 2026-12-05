package oop_162829_jeremykaunang.week13

import java.io.File
import java.io.FileNotFoundException

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)
fun TradeRecord.toCsv(): String = "$id,$symbol,$type,$margin,$pnl"
fun fromCsvTrade(line: String): TradeRecord? {
    val parts = line.split(",")
    return TradeRecord(
        id = parts[0].toInt(),
        symbol = parts[1],
        type = parts[2],
        margin = parts[3].toDouble(),
        pnl = parts[4].toDouble()
    )
}
fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { writer.println(it.toCsv()) }
    }
}
fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull { fromCsvTrade(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File tidak ditemukan!")
        emptyList()
    }
}
fun main() {
    val trades = listOf(
        TradeRecord(1, "BTCUSDT", "Long", 100.0, 25.5),
        TradeRecord(2, "ETHUSDT", "Short", 50.0, -10.0),
        TradeRecord(3, "SOLUSDT", "Long", 75.0, 12.25)
    )
    saveTrades(trades, "crypto_trades.csv")
    File("crypto_trades.csv").appendText("CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n")
    val loadedData = loadTrades("crypto_trades.csv")
    val totalPnl = loadedData.sumOf { it.pnl }

    println("=== VALID TRADES ===")
    loadedData.forEach { println(it) }
    println("==== TOTAL PnL BERSIH: $totalPnl ====")
}


