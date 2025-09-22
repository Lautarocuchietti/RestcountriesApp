package com.cuchiettilautaro.restcountriesapp.ui.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import com.cuchiettilautaro.restcountriesapp.R
import com.cuchiettilautaro.restcountriesapp.data.Country
import com.cuchiettilautaro.restcountriesapp.ui.DetailActivity

class CountryAdapter(private val countries: List<Country>) :
    RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    class CountryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCountryName: TextView = view.findViewById(R.id.tvCountryName)
        val ivFlag: ImageView = view.findViewById(R.id.ivFlag)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = countries[position]
        holder.tvCountryName.text = country.name.common

        Picasso.get().load(country.flags?.png).into(holder.ivFlag)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("country_name", country.name.common)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = countries.size
}
