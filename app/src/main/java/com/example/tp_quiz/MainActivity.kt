package com.example.tp_quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Application()
        }
    }
}

var score = 0;
var correct = false;

@Composable
fun Application() {

    var page by remember { mutableStateOf(0) }

    when (page) {
        0 -> Accueil(page = { page = it })
        1 -> Question1(page = { page = it })
        11 -> Reponse1(page = { page = it })
        2 -> Question2(page = { page = it })
        22 -> Reponse2(page = { page = it })
        3 -> Question3(page = { page = it })
        33 -> Reponse3(page = { page = it })
        4 -> Question4(page = { page = it })
        44 -> Reponse4(page = { page = it })
        5 -> Question5(page = { page = it })
        55 -> Reponse5(page = { page = it })
        6 -> Resultat(page = {page = it })
    }
}

@Composable
fun Accueil(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Bienvenue sur le quiz",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(60.dp))
        Text(
            text = "5 questions de culture générale sur le Québec",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(60.dp))
        Button(onClick = { page(1) }) {
            Text(
                text = "Démarrer le quiz",
                fontSize = 30.sp,
            )
        }
    }
}

@Composable
fun Question1(page: (Int) -> Unit) {
    var reponse by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quelle est la capitale du Québec ?",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(30.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                reponse = 1;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 1) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Montréal",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 2;
                correct = true;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 2) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Québec",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 3;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 3) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Chicoutimi",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            if (reponse != 0) {
                if (correct) {
                    score++;
                }
                page(11)
            } }) {
            Text(
                text = "Valider",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Reponse1(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (correct) {
            Text(
                text = "Bonne réponse",
                fontSize = 30.sp,
                color = Color.Green
            )
        } else {
            Text(
                text = "Mauvaise réponse",
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "La bonne réponse était :",
                fontSize = 30.sp)
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Québec",
                fontSize = 30.sp,
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "La ville de Québec est la capitale nationale de la province de Québec",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            page(2)
        }) {
            Text(
                text = "Question suivante",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Question2(page: (Int) -> Unit) {
    var reponse by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quelle colline se trouve à Montréal ?",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(30.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                reponse = 1;
                correct = true;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 1) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Le mont Royal",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 2;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 2) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Le mont Blanc",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 3;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 3) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "L'Everest",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            if (reponse != 0) {
                if (correct) {
                    score++;
                }
                page(22)
            } }) {
            Text(
                text = "Valider",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Reponse2(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (correct) {
            Text(
                text = "Bonne réponse",
                fontSize = 30.sp,
                color = Color.Green
            )
        } else {
            Text(
                text = "Mauvaise réponse",
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "La bonne réponse était :",
                fontSize = 30.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Le mont Royal",
                fontSize = 30.sp,
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "Le mont Royal se situe à l'intérieur de Montréal, c'est le point culminant de la ville",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            page(3)
        }) {
            Text(
                text = "Question suivante",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Question3(page: (Int) -> Unit) {
    var reponse by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quelle est la devise du Québec ?",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(30.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                reponse = 1;
                correct = true;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 1) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Je me souviens",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 2;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 2) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Je m'en rappelle",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 3;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 3) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "J'ai oublié",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            if (reponse != 0) {
                if (correct) {
                    score++;
                }
                page(33)
            } }) {
            Text(
                text = "Valider",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Reponse3(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (correct) {
            Text(
                text = "Bonne réponse",
                fontSize = 30.sp,
                color = Color.Green
            )
        } else {
            Text(
                text = "Mauvaise réponse",
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "La bonne réponse était :",
                fontSize = 30.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Je me souviens",
                fontSize = 30.sp,
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "La devise 'Je me souviens' invite les Québécois à garder vivante la mémoire de leur histoire, de leurs origines et de ceux qui ont façonné le Québec",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            page(4)
        }) {
            Text(
                text = "Question suivante",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Question4(page: (Int) -> Unit) {
    var reponse by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quel plat est originaire du Québec ?",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(30.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                reponse = 1;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 1) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "La pizza",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 2;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 2) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Les sushis",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 3;
                correct = true;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 3) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "La poutine",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            if (reponse != 0) {
                if (correct) {
                    score++;
                }
                page(44)
            } }) {
            Text(
                text = "Valider",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Reponse4(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (correct) {
            Text(
                text = "Bonne réponse",
                fontSize = 30.sp,
                color = Color.Green
            )
        } else {
            Text(
                text = "Mauvaise réponse",
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "La bonne réponse était :",
                fontSize = 30.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "La poutine",
                fontSize = 30.sp,
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "La poutine est un plat emblématique du Québec né dans les années 1950",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            page(5)
        }) {
            Text(
                text = "Question suivante",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Question5(page: (Int) -> Unit) {
    var reponse by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quelle est la langue majoritairement parlée au Québec ?",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(30.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                reponse = 1;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 1) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "L'anglais",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 2;
                correct = true;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 2) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "Le français",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {
                reponse = 3;
                correct = false;
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reponse == 3) Color.Blue else Color.Gray
            )
        ) {
            Text(
                text = "L'espagnol",
                fontSize = 30.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            if (reponse != 0) {
                if (correct) {
                    score++;
                }
                page(55)
            } }) {
            Text(
                text = "Valider",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Reponse5(page: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (correct) {
            Text(
                text = "Bonne réponse",
                fontSize = 30.sp,
                color = Color.Green
            )
        } else {
            Text(
                text = "Mauvaise réponse",
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "La bonne réponse était :",
                fontSize = 30.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Le français",
                fontSize = 30.sp,
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "Le français est la langue officielle et commune de la province du Québec",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            page(6)
        }) {
            Text(
                text = "Voir le résultat",
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun Resultat(page: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Score final :",
            fontSize = 40.sp
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "$score/5",
            fontSize = 60.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .border(
                    width = 3.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(40.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            score = 0;
            page(0)
        }) {
            Text(
                text = "Retour à l'accueil",
                fontSize = 30.sp
                )
        }
    }
}