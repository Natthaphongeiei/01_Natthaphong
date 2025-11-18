package com.natthaphong.manupsc.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.natthaphong.manupsc.R

class MainActivity : AppCompatActivity() {

    lateinit var navController: NavController
    lateinit var appBarConfiguration: AppBarConfiguration
    lateinit var navHostFragment: NavHostFragment
    lateinit var mainToolbar: Toolbar
    lateinit var mainDrawable: DrawerLayout
    lateinit var mainNavigationView: NavigationView
    lateinit var mainBottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mainToolbar = findViewById(R.id.Main_Toolbar)
        mainDrawable = findViewById(R.id.Drawer_layout)
        mainNavigationView = findViewById(R.id.Main_NavigationView)
        mainBottomNavigationView = findViewById(R.id.Main_bottom_navugation_view)

        navHostFragment = supportFragmentManager.findFragmentById(R.id.Main_Nav_Host) as NavHostFragment
        navController = navHostFragment.navController


        appBarConfiguration = AppBarConfiguration.Builder(
            setOf(
                R.id.HomeFragment,
                R.id.ProductFragment,
                R.id.AddProductFragment,
                R.id.NotificationFragment,
                R.id.AccountFragment
            )
        ).setOpenableLayout(mainDrawable).build()

        setSupportActionBar(mainToolbar)

        setupActionBarWithNavController(navController, appBarConfiguration)

        mainNavigationView.setupWithNavController(navController)

        mainBottomNavigationView.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
    }
}