package com.example.navigation
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
class AgendaPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment)  {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> EventosFragment()
            1 -> ProgresoFragment()
            2 -> CompletadasFragment()

            else -> Fragment()
        }
    }
}