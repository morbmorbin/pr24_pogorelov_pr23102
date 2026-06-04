package com.example.pr232


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class OnBoardAdapter(
    private val items: List<OnBoardItem>
) : RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {

    class OnBoardViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val image: ImageView =
            view.findViewById(R.id.imageOnboard)

        val title: TextView =
            view.findViewById(R.id.titleOnboard)

        val description: TextView =
            view.findViewById(R.id.descriptionOnboard)

        val dot1: ImageView =
            view.findViewById(R.id.dot1)

        val dot2: ImageView =
            view.findViewById(R.id.dot2)

        val dot3: ImageView =
            view.findViewById(R.id.dot3)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnBoardViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_onboard,
                parent,
                false
            )

        return OnBoardViewHolder(view)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(
        holder: OnBoardViewHolder,
        position: Int
    ) {

        val item = items[position]

        holder.image.setImageResource(item.image)
        holder.title.text = item.title
        holder.description.text = item.description

        holder.dot1.setImageResource(R.drawable.inactive_dot)
        holder.dot2.setImageResource(R.drawable.inactive_dot)
        holder.dot3.setImageResource(R.drawable.inactive_dot)

        when(position) {
            0 -> holder.dot1.setImageResource(R.drawable.active_dot)
            1 -> holder.dot2.setImageResource(R.drawable.active_dot)
            2 -> holder.dot3.setImageResource(R.drawable.active_dot)
        }
    }
}