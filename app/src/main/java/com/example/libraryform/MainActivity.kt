
package com.example.libraryform

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.libraryform.databinding.ActivityMainBinding

class MainActivity : FragmentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        installSplashScreen()

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {

            supportFragmentManager.beginTransaction()
                .replace(
                    binding.fragmentContainer.id,
                    BookFormFragment()
                )
                .commit()
        }
    }
}
