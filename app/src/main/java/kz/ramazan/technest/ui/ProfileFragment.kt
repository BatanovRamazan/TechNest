package kz.ramazan.technest.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ShopStore
import java.text.NumberFormat
import java.util.Locale

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val textUser = view.findViewById<TextView>(R.id.textUser)
        val name = view.findViewById<TextInputEditText>(R.id.editName)
        val email = view.findViewById<TextInputEditText>(R.id.editEmail)

        name.setText(ShopStore.profileName(requireContext()))
        email.setText(ShopStore.profileEmail(requireContext()))
        updateUser(textUser)

        view.findViewById<MaterialButton>(R.id.buttonSaveProfile).setOnClickListener {
            val n = name.text?.toString()?.trim().orEmpty()
            val e = email.text?.toString()?.trim().orEmpty()

            if (n.isBlank() || e.isBlank()) {
                Toast.makeText(requireContext(), "Заполните имя и email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            ShopStore.saveProfile(requireContext(), n, e)
            updateUser(textUser)
            Toast.makeText(requireContext(), "Профиль сохранён", Toast.LENGTH_SHORT).show()
        }

        view.findViewById<MaterialButton>(R.id.buttonOrders).setOnClickListener {
            val orders = ShopStore.orders()
            val message = if (orders.isEmpty()) {
                "У вас пока нет оформленных заказов."
            } else {
                orders.joinToString("\n\n") {
                    val total = NumberFormat.getNumberInstance(Locale("ru", "KZ")).format(it.total)
                    "Заказ №${it.id}\n${it.createdAt}\nТоваров: ${it.itemCount}\n$total ₸"
                }
            }

            AlertDialog.Builder(requireContext())
                .setTitle("История заказов")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show()
        }

        view.findViewById<MaterialButton>(R.id.buttonAbout).setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("О приложении")
                .setMessage(
                    "TechNest\n\n" +
                    "Интернет-магазин электроники для курсовой работы по мобильной разработке.\n\n" +
                    "Автор: Batanov Ramazan\n" +
                    "Группа: IT-301\n" +
                    "Версия: 1.0"
                )
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun updateUser(text: TextView) {
        val name = ShopStore.profileName(requireContext())
        val email = ShopStore.profileEmail(requireContext())
        text.text = if (name.isBlank()) {
            "Гость"
        } else {
            "$name\n$email"
        }
    }
}
