package com.ruhlan.graphqlimpl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ruhlan.graphqlimpl.presentation.CountryViewModel
import com.ruhlan.graphqlimpl.ui.theme.GraphQLImplTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<CountryViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GraphQLImplTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val countryState by viewModel.countryResult.collectAsStateWithLifecycle()

                    Column(modifier = Modifier.padding(innerPadding)) {
                        LazyColumn {
                            items(
                                items = countryState
                            ) {
                                val annotatedString = buildAnnotatedString {
                                    append(it.name + " ")
                                    withStyle(style = SpanStyle(color = Color.Red)) {
                                        append(it.code)
                                    }
                                }

                                Text(text = annotatedString)
                            }
                        }
                    }
                }
            }
        }
    }
}
