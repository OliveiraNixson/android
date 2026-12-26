package com.example.android_playground

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.android_playground.ui.theme.AndroidplaygroundTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calculdora(isVip = true, products = mapOf(), client = "Rodrigo")
        }
    }
}

@Composable
fun Calculdora(isVip: Boolean, products: Map<String, Double>, client: String? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ){
        val client = getCustomerName(client)
        val items = getItems(products)
        val subtotal = calculateSubtotal(products)
        val discount = calculateDiscount(subtotal = subtotal, isVip = isVip)
        val shipping = calculateShipping(subtotal)
        val finalPrice = calculateFinalPrice(subtotal = subtotal, shipping = shipping, discount = discount)
        Text(text = "Cliente: $client")
        for(item in items){
            Text(text= "item: ")
        }
        Text(text = "Cliente Vip: $isVip")
        Text(text = "subtotal $subtotal")
        Text(text = "Frete: $shipping")
        Text(text = "Final price: $finalPrice")
    }
}

//@Preview(showBackground = true)
//@Composable
//fun CalculadoraPreview() {
//    AndroidplaygroundTheme {
//        Calculdora(true, listOf(10.0,20.0,30.0), null, )
//    }
//}

fun calculateSubtotal(
    products: Map<String, Double>
): Double{
    var subTotal: Double = 0.0
    var items = mutableListOf<String>()
    for ((product, price) in products){
        subTotal += price
    }

    return subTotal
}

fun getItems(
    products: Map<String, Double>
): List<String> {
    var items = mutableListOf<String>()
    for ((product, price) in products){
        items.add(product)
    }

    return items
}

fun calculateShipping(
    subtotal: Double
): Double {
    if(subtotal > 500){
        return 0.0
    }else{
        return 50.0
    }
}

fun calculateDiscount(
    subtotal: Double,
    isVip: Boolean?
): Double {
    var vip:Boolean = isVip ?: true
    if(vip){
        return subtotal*0.15
    }else if( subtotal > 1000.0){
        return subtotal*0.1
    }else{
        return 0.0
    }
}

fun calculateFinalPrice(
    subtotal: Double,
    shipping: Double,
    discount: Double
): Double{
    return subtotal + shipping - discount
}

fun getCustomerName(name: String?): String{
    return name ?: "Visitante"
}

fun countValidProducts(products: List<Double?>): Int{
    return products.filterNotNull().count()
}

fun calculateAverage(prices: List<Double?>): Double{
    val averagePrice = prices.filterNotNull().average()

    return averagePrice
}

fun applyDiscount(
    prices: List<Double>,
    discount: Double = 20.00
): List<Double>{
    return prices.map{ it*(1 - discount/100.0) }
}

fun removeDuplicates(numbers: List<Int>): Set<Int>{
    val result = mutableSetOf<Int>()
    numbers.forEach{
        result.add(it)
    }
    return result
}

fun findProduct(products: List<String>, name: String): String? {
    var result: String? = products.find{ it.equals(name, ignoreCase = true) }

    return result
}


fun findMostExpensive(prices: List<Double?>): Double?{
    return prices.filterNotNull().max() ?: 0.0
}

fun findCheapest(prices: List<Double?>): Double?{
    return prices.filterNotNull().min() ?: 0.0
}






