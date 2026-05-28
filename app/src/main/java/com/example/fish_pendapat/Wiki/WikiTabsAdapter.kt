import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.fish_pendapat.Wiki.Tab1Fragment
import com.example.fish_pendapat.Wiki.Tab2Fragment
import com.example.fish_pendapat.Wiki.Tab3Fragment
import com.example.fish_pendapat.Wiki.Tab4Fragment

class WikiTabsAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {


    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> Tab1Fragment()
            1 -> Tab2Fragment()
            2 -> Tab3Fragment()
            3 -> Tab4Fragment()
            else -> throw IllegalStateException("Posisi tidak valid")
        }
    }
}