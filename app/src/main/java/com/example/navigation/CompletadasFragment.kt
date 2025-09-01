package com.example.navigation
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
class CompletadasFragment:Fragment()  {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_completadas, container, false)
    }
}