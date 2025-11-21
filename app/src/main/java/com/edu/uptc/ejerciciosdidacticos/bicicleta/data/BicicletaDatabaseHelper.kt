package com.edu.uptc.ejerciciosdidacticos.bicicleta.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDTO

class BicicletaDatabaseHelper(context: Context): SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object{
        private var DATABASE_NAME = "bicicletas.db"
        private var DATABASE_VERSION = 1
        private var TABLE_NAME = "bicicleta"
        private var COLUMN_CODE = "code"
        private var COLUMN_BRAND = "brand"
        private var COLUMN_COLOR = "color"
        private var COLUMN_TYPE = "type"
        private var COLUMN_MODEL = "model"
        private var COLUMN_PRICE = "price"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val queryCreate = "CREATE TABLE $TABLE_NAME($COLUMN_CODE TEXT PRIMARY KEY, $COLUMN_BRAND TEXT, $COLUMN_COLOR TEXT, $COLUMN_TYPE TEXT, $COLUMN_MODEL TEXT, $COLUMN_PRICE REAL)"
        db?.execSQL(queryCreate)

        // Insertar algunas bicicletas de ejemplo
        val bicicletas = listOf(
            BicicletaDTO("01", "Wilier", "Rosado", "Carreras", "2025", 1200000.0),
            BicicletaDTO("02", "Specialized", "Negro", "Ruta", "2024", 2500000.0),

        )

        bicicletas.forEach { bike ->
            val values = ContentValues().apply {
                put(COLUMN_CODE, bike.code)
                put(COLUMN_BRAND, bike.brand)
                put(COLUMN_COLOR, bike.color)
                put(COLUMN_TYPE, bike.type)
                put(COLUMN_MODEL, bike.model)
                put(COLUMN_PRICE, bike.price)
            }
            db?.insert(TABLE_NAME, null, values)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val sqlDrop = "DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(sqlDrop)
        this.onCreate(db)
    }

    fun insertBicicleta(bicicleta: BicicletaDTO){
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CODE, bicicleta.code)
            put(COLUMN_BRAND, bicicleta.brand)
            put(COLUMN_COLOR, bicicleta.color)
            put(COLUMN_TYPE, bicicleta.type)
            put(COLUMN_MODEL, bicicleta.model)
            put(COLUMN_PRICE, bicicleta.price)
        }
        db.insert(TABLE_NAME, null, values)
        db.close()
    }

    fun updateBicicleta(bicicleta: BicicletaDTO){
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_BRAND, bicicleta.brand)
            put(COLUMN_COLOR, bicicleta.color)
            put(COLUMN_TYPE, bicicleta.type)
            put(COLUMN_MODEL, bicicleta.model)
            put(COLUMN_PRICE, bicicleta.price)
        }
        val whereClause = "$COLUMN_CODE = ?"
        val whereArgs = arrayOf(bicicleta.code)
        db.update(TABLE_NAME, values, whereClause, whereArgs)
        db.close()
    }

    fun getBicicletas(): List<BicicletaDTO>{
        val bicicletasList = mutableListOf<BicicletaDTO>()
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME"
        val cursor = db.rawQuery(query, null)
        while(cursor.moveToNext()){
            val code = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODE))
            val brand = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BRAND))
            val color = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COLOR))
            val type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE))
            val model = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MODEL))
            val price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE))
            val bicicleta = BicicletaDTO(code, brand, color, type, model, price)
            bicicletasList.add(bicicleta)
        }
        cursor.close()
        db.close()
        return bicicletasList
    }

    fun deleteBicicletaByCode(code: String){
        val db = writableDatabase
        val whereClause = "$COLUMN_CODE = ?"
        val whereArgs = arrayOf(code)
        db.delete(TABLE_NAME, whereClause, whereArgs)
        db.close()
    }

    fun getBicicletaByCode(bikeCode: String): BicicletaDTO{
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_CODE = ?"
        val cursor = db.rawQuery(query, arrayOf(bikeCode))
        cursor.moveToFirst()
        val code = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODE))
        val brand = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BRAND))
        val color = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COLOR))
        val type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE))
        val model = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MODEL))
        val price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE))
        cursor.close()
        db.close()
        return BicicletaDTO(code, brand, color, type, model, price)
    }

    fun validateBicicletaExists(code: String): Boolean{
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME WHERE $COLUMN_CODE = ?"
        val cursor = db.rawQuery(query, arrayOf(code))
        val exists = cursor.count > 0
        db.close()
        cursor.close()
        return exists
    }
}