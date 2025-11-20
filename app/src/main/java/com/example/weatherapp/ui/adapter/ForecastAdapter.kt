package com.example.weatherapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.weatherapp.R
import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.utils.Constants
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.roundToInt

class ForecastAdapter(private var forecastList: List<ForecastItem>) :
    RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder>() {

    inner class ForecastViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvForecastDate: TextView = itemView.findViewById(R.id.tvForecastDate)
        val tvForecastTime: TextView = itemView.findViewById(R.id.tvForecastTime)
        val ivForecastIcon: ImageView = itemView.findViewById(R.id.ivForecastIcon)
        val tvForecastTemp: TextView = itemView.findViewById(R.id.tvForecastTemp)
        val tvForecastDescription: TextView = itemView.findViewById(R.id.tvForecastDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ForecastViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_forecast, parent, false)
        return ForecastViewHolder(view)
    }

    override fun onBindViewHolder(holder: ForecastViewHolder, position: Int) {
        val forecast = forecastList[position]

        // Format date and time
        val dateFormat = SimpleDateFormat("EEEE", Locale.getDefault())
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        val date = Date(forecast.dt * 1000)

        holder.tvForecastDate.text = dateFormat.format(date)
        holder.tvForecastTime.text = timeFormat.format(date)

        // Set temperature
        holder.tvForecastTemp.text = "${forecast.main.temp.roundToInt()}°C"

        // Set weather description
        holder.tvForecastDescription.text = forecast.weather.firstOrNull()?.description?.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
        } ?: ""

        // Load weather icon
        val iconUrl = Constants.getWeatherIconUrl(forecast.weather.firstOrNull()?.icon ?: "")
        Glide.with(holder.itemView.context)
            .load(iconUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(holder.ivForecastIcon)
    }

    override fun getItemCount(): Int = forecastList.size

    fun updateData(newForecastList: List<ForecastItem>) {
        forecastList = newForecastList
        notifyDataSetChanged()
    }
}
