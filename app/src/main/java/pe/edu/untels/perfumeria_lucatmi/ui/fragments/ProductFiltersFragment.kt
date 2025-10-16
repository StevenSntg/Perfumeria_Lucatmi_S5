package pe.edu.untels.perfumeria_lucatmi.ui.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R

class ProductFiltersFragment : Fragment() {

    // Referencias a las vistas
    private lateinit var editTextSearch: EditText
    private lateinit var buttonSearch: Button
    private lateinit var checkBoxMen: CheckBox
    private lateinit var checkBoxWomen: CheckBox
    private lateinit var checkBoxUnisex: CheckBox
    private lateinit var radioGroupCategory: RadioGroup
    private lateinit var radioButtonAll: RadioButton
    private lateinit var radioButtonFloral: RadioButton
    private lateinit var radioButtonWoody: RadioButton
    private lateinit var radioButtonFresh: RadioButton
    private lateinit var radioButtonOriental: RadioButton
    private lateinit var buttonApplyFilters: Button
    private lateinit var buttonClearFilters: Button

    // Interfaz para comunicación con la Activity (Context Activity)
    interface OnFiltersChangeListener {
        fun onSearchPerformed(query: String)
        fun onFiltersApplied(types: List<String>, category: String)
        fun onFiltersCleaned()
    }

    private var listener: OnFiltersChangeListener? = null

    companion object {
        private const val TAG = "ProductFiltersFragment"

        fun newInstance(): ProductFiltersFragment {
            return ProductFiltersFragment()
        }
    }

    // Ciclo de vida del Fragment

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d(TAG, "onAttach() - Fragment adjuntado al contexto")

        // Verificar que la Activity implementa la interfaz
        if (context is OnFiltersChangeListener) {
            listener = context
        } else {
            throw RuntimeException("$context debe implementar OnFiltersChangeListener")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Fragment creado")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() - Inflando vista del Fragment")
        return inflater.inflate(R.layout.fragment_product_filters, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - Vista creada, inicializando referencias")

        inicializarReferencias(view)
        configurarEventos()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Fragment visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Fragment en primer plano")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Fragment pausado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Fragment detenido")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView() - Vista del Fragment destruida")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - Fragment destruido")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "onDetach() - Fragment desconectado del contexto")
        listener = null
    }

    // Métodos privados

    private fun inicializarReferencias(view: View) {
        editTextSearch = view.findViewById(R.id.editTextSearch)
        buttonSearch = view.findViewById(R.id.buttonSearch)
        checkBoxMen = view.findViewById(R.id.checkBoxMen)
        checkBoxWomen = view.findViewById(R.id.checkBoxWomen)
        checkBoxUnisex = view.findViewById(R.id.checkBoxUnisex)
        radioGroupCategory = view.findViewById(R.id.radioGroupCategory)
        radioButtonAll = view.findViewById(R.id.radioButtonAll)
        radioButtonFloral = view.findViewById(R.id.radioButtonFloral)
        radioButtonWoody = view.findViewById(R.id.radioButtonWoody)
        radioButtonFresh = view.findViewById(R.id.radioButtonFresh)
        radioButtonOriental = view.findViewById(R.id.radioButtonOriental)
        buttonApplyFilters = view.findViewById(R.id.buttonApplyFilters)
        buttonClearFilters = view.findViewById(R.id.buttonClearFilters)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun configurarEventos() {
        // Evento Click en Button Buscar
        buttonSearch.setOnClickListener {
            val query = editTextSearch.text.toString().trim()
            Log.d(TAG, "Click en Button Buscar - Query: $query")

            if (query.isEmpty()) {
                // SnackBar: Mensaje de advertencia
                view?.let { v ->
                    Snackbar.make(v, "Ingrese un término de búsqueda", Snackbar.LENGTH_SHORT).show()
                }
            } else {
                listener?.onSearchPerformed(query)
            }
        }

        // Evento Click en Button Aplicar Filtros
        buttonApplyFilters.setOnClickListener {
            Log.d(TAG, "Click en Button Aplicar Filtros")

            val selectedTypes = obtenerTiposSeleccionados()
            val selectedCategory = obtenerCategoriaSeleccionada()

            listener?.onFiltersApplied(selectedTypes, selectedCategory)
        }

        // Evento Click en Button Limpiar
        buttonClearFilters.setOnClickListener {
            Log.d(TAG, "Click en Button Limpiar")

            limpiarFiltros()
            listener?.onFiltersCleaned()
        }

        // Evento Clic en CheckBoxes
        checkBoxMen.setOnCheckedChangeListener { _, isChecked ->
            Log.d(TAG, "CheckBox Hombre: $isChecked")
        }

        checkBoxWomen.setOnCheckedChangeListener { _, isChecked ->
            Log.d(TAG, "CheckBox Mujer: $isChecked")
        }

        checkBoxUnisex.setOnCheckedChangeListener { _, isChecked ->
            Log.d(TAG, "CheckBox Unisex: $isChecked")
        }

        // Evento cambio en RadioGroup
        radioGroupCategory.setOnCheckedChangeListener { _, checkedId ->
            val categoryName = when (checkedId) {
                R.id.radioButtonAll -> "Todos"
                R.id.radioButtonFloral -> "Floral"
                R.id.radioButtonWoody -> "Amaderado"
                R.id.radioButtonFresh -> "Fresco"
                R.id.radioButtonOriental -> "Oriental"
                else -> "Desconocido"
            }
            Log.d(TAG, "RadioGroup cambió a: $categoryName")
        }
    }

    private fun obtenerTiposSeleccionados(): List<String> {
        val types = mutableListOf<String>()

        if (checkBoxMen.isChecked) {
            types.add("Para Hombre")
        }
        if (checkBoxWomen.isChecked) {
            types.add("Para Mujer")
        }
        if (checkBoxUnisex.isChecked) {
            types.add("Unisex")
        }

        return types
    }

    private fun obtenerCategoriaSeleccionada(): String {
        return when (radioGroupCategory.checkedRadioButtonId) {
            R.id.radioButtonAll -> "Todos"
            R.id.radioButtonFloral -> "Floral"
            R.id.radioButtonWoody -> "Amaderado"
            R.id.radioButtonFresh -> "Fresco"
            R.id.radioButtonOriental -> "Oriental"
            else -> "Todos"
        }
    }

    private fun limpiarFiltros() {
        editTextSearch.text.clear()
        checkBoxMen.isChecked = false
        checkBoxWomen.isChecked = false
        checkBoxUnisex.isChecked = false
        radioButtonAll.isChecked = true

        Log.d(TAG, "Filtros limpiados")
    }
}
