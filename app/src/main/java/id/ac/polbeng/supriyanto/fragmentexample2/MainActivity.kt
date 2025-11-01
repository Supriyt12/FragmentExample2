package id.ac.polbeng.supriyanto.fragmentexample2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.supriyanto.fragmentexample2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), Coordinator {

    private lateinit var binding: ActivityMainBinding
    private var fragBookDescription: BookDescription? = null
    private var fragBookTitle: BookTitle? = null

    private val BOOK_TITLE_TAG = "bookTitleFragment"
    private val BOOK_DESCRIPTION_TAG = "bookDescriptionFragment"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            fragBookTitle = BookTitle()
            fragBookDescription = BookDescription()

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_book_title, fragBookTitle!!, BOOK_TITLE_TAG)
                .replace(R.id.fragment_book_description, fragBookDescription!!, BOOK_DESCRIPTION_TAG)
                .commit()
        } else {
            fragBookTitle = supportFragmentManager.findFragmentByTag(BOOK_TITLE_TAG) as? BookTitle
            fragBookDescription = supportFragmentManager.findFragmentByTag(BOOK_DESCRIPTION_TAG) as? BookDescription
        }
    }

    override fun onBookChanged(index: Int) {
        fragBookDescription?.changeDescription(index)
    }
}
