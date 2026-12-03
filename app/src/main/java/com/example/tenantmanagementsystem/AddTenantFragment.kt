package com.example.tenantmanagementsystem

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import java.math.BigDecimal

class AddTenantFragment : Fragment() {

    private val tag = "TENANT_LIFECYCLE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "AddTenantFragment: onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(tag, "AddTenantFragment: onCreateView")
        return inflater.inflate(
            R.layout.fragment_add_tenant,
            container,
            false
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(tag, "AddTenantFragment: onViewCreated")

        val nameEditText = view.findViewById<EditText>(R.id.tenantNameEditText)
        val phoneEditText = view.findViewById<EditText>(R.id.phoneEditText)
        val rentEditText = view.findViewById<EditText>(R.id.rentEditText)
        val saveButton = view.findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val rent = rentEditText.text.toString().trim()

            if (name.isEmpty()) {
                nameEditText.error = "Enter the tenant's name"
                nameEditText.requestFocus()
                return@setOnClickListener
            }
            nameEditText.error = null

            if (phone.isEmpty()) {
                phoneEditText.error = "Enter a phone number"
                phoneEditText.requestFocus()
                return@setOnClickListener
            }

            val digitsOnly = phone.filter { it.isDigit() }
            if (digitsOnly.length !in 10..13) {
                phoneEditText.error = "Enter a valid phone number (10–13 digits)"
                phoneEditText.requestFocus()
                return@setOnClickListener
            }
            phoneEditText.error = null

            val rentAmount = rent.toBigDecimalOrNull()
            if (rentAmount == null || rentAmount <= BigDecimal.ZERO) {
                rentEditText.error = "Enter a valid rent amount greater than zero"
                rentEditText.requestFocus()
                return@setOnClickListener
            }
            rentEditText.error = null

            val tenant = Tenant(name, phone, rentAmount.stripTrailingZeros().toPlainString())
            TenantRepository.addTenant(requireContext(), tenant)

            Toast.makeText(
                requireContext(),
                "Tenant saved successfully",
                Toast.LENGTH_SHORT
            ).show()

            val action = AddTenantFragmentDirections
                .actionAddTenantFragmentToViewTenantsFragment(tenant)
            findNavController().navigate(action)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "AddTenantFragment: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "AddTenantFragment: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "AddTenantFragment: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "AddTenantFragment: onStop")
    }

    override fun onDestroyView() {
        Log.d(tag, "AddTenantFragment: onDestroyView")
        super.onDestroyView()
    }

    override fun onDestroy() {
        Log.d(tag, "AddTenantFragment: onDestroy")
        super.onDestroy()
    }
}
