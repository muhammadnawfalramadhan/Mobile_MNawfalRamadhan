package com.example.nawfal_3tif.Home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.nawfal_3tif.Home.Pertemuan2.SecondActivity
import com.example.nawfal_3tif.Home.Pertemuan3.ThirdActivity
import com.example.nawfal_3tif.Home.Pertemuan4.FourthActivity
import com.example.nawfal_3tif.Home.Pertemuan5.FifthActivity
import com.example.nawfal_3tif.Home.pertemuan_6.SixthActivity
import com.example.nawfal_3tif.Home.Pertemuan7.SeventhActivity
import com.example.nawfal_3tif.Home.Pertemuan_10.tenthActivity
import com.example.nawfal_3tif.Home.Pertemuan_11.EleventActivity
import com.example.nawfal_3tif.R
import com.example.nawfal_3tif.data.api.CatFactApiClient
import com.example.nawfal_3tif.data.api.PhotoApiClient
import com.example.nawfal_3tif.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Home"
        }

        val sharedPref = requireContext().getSharedPreferences("user_pref", Context.MODE_PRIVATE)
        val username = sharedPref.getString("username", "User")
        binding.tvWelcome.text = "Selamat datang, $username!"

        binding.btnToSecond.setOnClickListener {
            startActivity(Intent(requireContext(), SecondActivity::class.java))
        }

        binding.btnToThird.setOnClickListener {
            startActivity(Intent(requireContext(), ThirdActivity::class.java))
        }

        binding.btnToFourth.setOnClickListener {
            val intent = Intent(requireContext(), FourthActivity::class.java)
            intent.putExtra("name", "Politeknik Caltex Riau")
            intent.putExtra("from", "Rumbai")
            intent.putExtra("age", 25)
            startActivity(intent)
        }

        binding.btnToFifth.setOnClickListener {
            startActivity(Intent(requireContext(), FifthActivity::class.java))
        }

        binding.btnToSeventh.setOnClickListener {
            startActivity(Intent(requireContext(), SeventhActivity::class.java))
        }

        binding.btnToTenth.setOnClickListener {
            startActivity(Intent(requireContext(), tenthActivity::class.java))
        }

        binding.btnToElevent.setOnClickListener {
            startActivity(Intent(requireContext(), EleventActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Logout")
                .setMessage("Apakah Anda yakin ingin logout?")
                .setPositiveButton("Ya") { dialog, _ ->
                    val editor = sharedPref.edit()
                    editor.clear()
                    editor.apply()

                    dialog.dismiss()

                    val intent = Intent(requireContext(), SixthActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    requireActivity().finish()
                }
                .setNegativeButton("Tidak") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        binding.btnRefresh.setOnClickListener {
            loadCatFact()
            loadPhoto()
        }
        loadCatFact()
        loadPhoto()
    }

    private fun loadCatFact() {
        lifecycleScope.launch {
            try {
                val response = CatFactApiClient.apiService.getCatFact()
                binding.tvCatFact.text = "\"${response.fact}\""
            } catch (e: Exception) {
                binding.tvCatFact.text = "Gagal mengambil fakta kucing."
            }
        }
    }

    private fun loadPhoto() {
        lifecycleScope.launch {
            try {
                val photos = PhotoApiClient.apiService.getPhotos()
                binding.containerPhotos.removeAllViews()
                for (photo in photos) {
                    val itemView = LayoutInflater.from(requireContext()).inflate(R.layout.item_photo, binding.containerPhotos, false)
                    val imgPhoto = itemView.findViewById<ImageView>(R.id.imgPhoto)
                    val tvAuthor = itemView.findViewById<TextView>(R.id.tvAuthor)

                    tvAuthor.text = photo.author
                    Glide.with(requireContext())
                        .load(photo.download_url)
                        .into(imgPhoto)

                    binding.containerPhotos.addView(itemView)
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
