package com.edu.uptc.ejerciciosdidacticos.venta.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class VentaDatabaseHelper(context: Context): SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object{
        private var DATABASE_NAME = "ventas.db"
        private var DATABASE_VERSION = 1
        private var TABLE_NAME = "venta"
        private var COLUMN_ID = "id"
        private var COLUMN_BIKE_CODE = "bikeCode"
        private var COLUMN_CUSTOMER_NAME = "customerName"
        private var COLUMN_QUANTITY = "quantity"
        private var COLUMN_TOTAL_AMOUNT = "totalAmount"
        private var COLUMN_SALE_DATE = "saleDate"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val queryCreate = "CREATE TABLE $TABLE_NAME($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COLUMN_BIKE_CODE TEXT, $COLUMN_CUSTOMER_NAME TEXT, $COLUMN_QUANTITY INTEGER, $COLUMN_TOTAL_AMOUNT REAL, $COLUMN_SALE_DATE TEXT)"
        db?.execSQL(queryCreate)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val sqlDrop = "DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(sqlDrop)
        this.onCreate(db)
    }

    fun insertVenta(venta: VentaDTO): Long{
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_BIKE_CODE, venta.bikeCode)
            put(COLUMN_CUSTOMER_NAME, venta.customerName)
            put(COLUMN_QUANTITY, venta.quantity)
            put(COLUMN_TOTAL_AMOUNT, venta.totalAmount)
            put(COLUMN_SALE_DATE, venta.saleDate)
        }
        val result = db.insert(TABLE_NAME, null, values)
        db.close()
        return result
    }

    fun updateVenta(venta: VentaDTO){
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_BIKE_CODE, venta.bikeCode)
            put(COLUMN_CUSTOMER_NAME, venta.customerName)
            put(COLUMN_QUANTITY, venta.quantity)
            put(COLUMN_TOTAL_AMOUNT, venta.totalAmount)
            put(COLUMN_SALE_DATE, venta.saleDate)
        }
        val whereClause = "$COLUMN_ID = ?"
        val whereArgs = arrayOf(venta.id.toString())
        db.update(TABLE_NAME, values, whereClause, whereArgs)
        db.close()
    }

    fun getVentas(): List<VentaDTO>{
        val ventasList = mutableListOf<VentaDTO>()
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME"
        val cursor = db.rawQuery(query, null)
        while(cursor.moveToNext()){
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val bikeCode = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKE_CODE))
            val customerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CUSTOMER_NAME))
            val quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY))
            val totalAmount = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_AMOUNT))
            val saleDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE))
            val venta = VentaDTO(id, bikeCode, customerName, quantity, totalAmount, saleDate)
            ventasList.add(venta)
        }
        cursor.close()
        db.close()
        return ventasList
    }

    fun deleteVentaById(ventaId: Int){
        val db = writableDatabase
        val whereClause = "$COLUMN_ID = ?"
        val whereArgs = arrayOf(ventaId.toString())
        db.delete(TABLE_NAME, whereClause, whereArgs)
        db.close()
    }

    fun getVentaById(ventaId: Int): VentaDTO{
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = ?"
        val cursor = db.rawQuery(query, arrayOf(ventaId.toString()))
        cursor.moveToFirst()
        val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
        val bikeCode = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKE_CODE))
        val customerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CUSTOMER_NAME))
        val quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY))
        val totalAmount = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_AMOUNT))
        val saleDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE))
        cursor.close()
        db.close()
        return VentaDTO(id, bikeCode, customerName, quantity, totalAmount, saleDate)
    }

    fun getVentaByBikeCode(bikeCode: String): VentaDTO?{
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_BIKE_CODE = ?"
        val cursor = db.rawQuery(query, arrayOf(bikeCode))
        return if(cursor.moveToFirst()){
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val bikeCode = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKE_CODE))
            val customerName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CUSTOMER_NAME))
            val quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY))
            val totalAmount = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_AMOUNT))
            val saleDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SALE_DATE))
            cursor.close()
            db.close()
            VentaDTO(id, bikeCode, customerName, quantity, totalAmount, saleDate)
        } else {
            cursor.close()
            db.close()
            null
        }
    }
}