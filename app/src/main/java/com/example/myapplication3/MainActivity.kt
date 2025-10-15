package com.example.myapplication3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.ClickableText
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.foundation.text.ClickableText
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.withStyle
import android.content.Intent
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import android.net.Uri
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import coil.compose.AsyncImage
import com.example.myapplication3.ui.theme.MyApplication3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication3Theme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "intro") {
                    composable("intro") { IntroScreen(navController) }
                    composable("ui_list") { UIComponentsListScreen(navController) }
                    composable("text_detail") { TextDetailScreen(navController) }
                    composable("image_detail") { ImageDetailScreen(navController) }
                    composable("textfield_detail") { TextFieldDetailScreen(navController) }
                    composable("row_detail") { RowLayoutDetailScreen(navController) }
                    composable("column_detail") { ColumnLayoutDetailScreen(navController) }
                    composable("passwordfield_detail") { PasswordFieldDetailScreen(navController) }

                }
            }
        }
    }
}

/* ---------------- Giao diện trang bìa  INTRO ---------------- */
@Composable
fun IntroScreen(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // 🔹 Góc trên phải: Họ tên và MSSV
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, end = 16.dp)
                .wrapContentWidth(Alignment.End),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "Nguyễn Thanh Sang",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "01234537633",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        // 🔹 Nội dung giữa màn hình
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.compose_logo),
                contentDescription = "Jetpack Compose Logo",
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("Jetpack Compose", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Jetpack Compose is a modern UI toolkit for Android using a declarative approach.",
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        // 🔹 Nút “I’m ready” ở dưới giữa
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button(
                onClick = { navController.navigate("ui_list") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
                modifier = Modifier
                    .padding(bottom = 24.dp)
            ) {
                Text("I’m ready", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}


/* --------------- Giao diện UI Components List (match image) --------------- */
@Composable
fun UIComponentsListScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "UI Components List",
            color = Color(0xFF2196F3),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(14.dp))

        SectionTitle("Display")
        // use ComponentRow to mimic rounded roomy card
        ComponentItem(title = "Text", desc = "Displays text") { navController.navigate("text_detail") }
        ComponentItem(title = "Image", desc = "Displays an image") { navController.navigate("image_detail") }

        SectionTitle("Input")
        ComponentItem(title = "TextField", desc = "Input field for text") { navController.navigate("textfield_detail") }
        ComponentItem(title = "PasswordField", desc = "Input field for passwords") { navController.navigate("passwordfield_detail") }

        SectionTitle("Layout")
        ComponentItem(title = "Column", desc = "Arranges elements vertically") { navController.navigate("column_detail") }
        ComponentItem(title = "Row", desc = "Arranges elements horizontally") { navController.navigate("row_detail") }

        Spacer(modifier = Modifier.height(12.dp))

        // final pink button
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
            Button(
                onClick = { /* action */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Tự tìm hiểu", color = Color(0xFFB71C1C), fontWeight = FontWeight.Bold)
                    Text("Tìm ra tất cả các thành phần UI Cơ bản", fontSize = 12.sp, color = Color(0xFFB71C1C))
                }
            }
        }
    }
}

@Composable
fun ComponentItem(title: String, desc: String, onClick: () -> Unit) {
    // mimic large rounded blue pill with inner left-aligned text
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFE3F2FD),
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = desc, fontSize = 12.sp, color = Color(0xFF424242))
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        color = Color(0xFF616161),
        fontSize = 14.sp,
        modifier = Modifier.padding(start = 8.dp, top = 8.dp, bottom = 4.dp)
    )
}

/* ----------------     Giao diện Text  (styled like slide) ---------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextDetailScreen(navController: NavHostController) {
    DetailScaffold(navController = navController, title = "Text Detail") { // <-- Đây là content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = buildAnnotatedString {
                    // "The "
                    withStyle(style = SpanStyle(fontSize = 22.sp, color = Color.Black)) {
                        append("The ")
                    }

                    // "quick" bị gạch ngang
                    withStyle(style = SpanStyle(textDecoration = TextDecoration.LineThrough, fontSize = 22.sp)) {
                        append("quick ")
                    }

                    // "B" to và đậm
                    withStyle(style = SpanStyle(color = Color(0xFFB57028), fontSize = 36.sp, fontWeight = FontWeight.Bold)) {
                        append("B")
                    }
                    // "rown"
                    withStyle(style = SpanStyle(color = Color(0xFFB57028), fontSize = 28.sp, fontWeight = FontWeight.Bold)) {
                        append("rown")
                    }

                    append("\n")

                    // "fox j u m p s "
                    withStyle(style = SpanStyle(fontSize = 20.sp, color = Color.Black)) {
                        append("fox j u m p s ")
                    }

                    // "over" in đậm
                    withStyle(style = SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)) {
                        append("over")
                    }

                    append("\n")

                    // "the " gạch chân
                    withStyle(style = SpanStyle(textDecoration = TextDecoration.Underline, fontSize = 20.sp)) {
                        append("the ")
                    }

                    // "lazy" in nghiêng
                    withStyle(style = SpanStyle(fontStyle = FontStyle.Italic, fontSize = 20.sp)) {
                        append("lazy ")
                    }

                    // "dog." bình thường
                    withStyle(style = SpanStyle(fontSize = 20.sp)) {
                        append("dog.")
                    }
                },
                textAlign = TextAlign.Center,
                lineHeight = 36.sp,
                modifier = Modifier.fillMaxWidth()
            )

        }
    }
}


/* ---------------- Giao diện Image Detail (2 images + link under first) ---------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageDetailScreen(navController: NavHostController) {
    val context = LocalContext.current
    val link = "https://giaothongvantaihochiminh.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"
    DetailScaffold(navController, "Images") {
        // Ảnh thứ nhất: logo UTH
        Image(
            painter = painterResource(id = R.drawable.logo_uth),
            contentDescription = "Logo UTH",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        // 🔗 Link nhấn được
        ClickableText(
            text = AnnotatedString(link),
            style = LocalTextStyle.current.copy(
                color = Color(0xFF1565C0),
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            onClick = {
                // Mở link trong trình duyệt
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                context.startActivity(intent)
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Ảnh thứ hai: logo GTVT
        Image(
            painter = painterResource(id = R.drawable.logo_gtvt),
            contentDescription = "Logo GTVT",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        // Chữ “In app” dưới ảnh thứ 2
        Text(
            text = "In app",
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/* ----------------Giao diện  TextField  ---------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldDetailScreen(navController: NavHostController) {
    var value by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TextField", color = Color(0xFF2196F3), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_arrow_right), // hoặc icon bạn dùng
                            contentDescription = "Back",
                            modifier = Modifier.size(28.dp),
                            tint = Color.Unspecified
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        // Quan trọng: dùng Box với contentAlignment = Center và apply innerPadding
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding), // đảm bảo không che lên AppBar
            contentAlignment = Alignment.Center // <-- căn giữa theo cả chiều dọc và ngang
        ) {
            // Column nhỏ chứa TextField và chú thích, căn giữa ngang
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.9f), // TextField chiếm 90% chiều rộng, căn giữa
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it },
                    placeholder = { Text("Thông tin nhập") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Tự động cập nhật dữ liệu theo textfield",
                    color = Color(0xFFD32F2F),
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (value.isNotEmpty()) {
                    Text("Kết quả: $value", color = Color.Gray)
                }
            }
        }
    }
}

// Giao diện passwordfiedl//
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordFieldDetailScreen(navController: NavHostController) {
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    DetailScaffold(navController, "PasswordField") {
        Text(
            text = "Nhập mật khẩu",
            fontSize = 16.sp,
            color = Color(0xFF424242),
            modifier = Modifier.padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Mật khẩu") },
            placeholder = { Text("Nhập mật khẩu") },
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    painterResource(id = R.drawable.ic_visibility)
                else
                    painterResource(id = R.drawable.ic_visibility_off)
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = image,
                        contentDescription = if (passwordVisible) "Ẩn mật khẩu" else "Hiện mật khẩu"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (password.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Mật khẩu hiện tại: $password", color = Color.Gray)
        }
    }
}


// Giao diện column //
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColumnLayoutDetailScreen(navController: NavHostController) {
    DetailScaffold(navController, "Column Layout") {
        Text(
            text = "Ví dụ sắp xếp các số sau theo chiều dọc ",
            fontSize = 16.sp,
            color = Color(0xFF424242),
            modifier = Modifier.padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .width(150.dp)
                    .height(50.dp),
                color = Color(0xFF64B5F6),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(" số 1", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            Surface(
                modifier = Modifier
                    .width(150.dp)
                    .height(50.dp),
                color = Color(0xFF2196F3),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(" số 2", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            Surface(
                modifier = Modifier
                    .width(150.dp)
                    .height(50.dp),
                color = Color(0xFF1565C0),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(" số 3", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
            Surface(
               modifier = Modifier
                   .width( width = 150.dp)
                   .height(height = 50.dp),
                color = Color(color = 0xFF1565C0),
                shape = RoundedCornerShape(size = 12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text( text = " số 4", color = Color.White , fontWeight = FontWeight.Bold )
                }
            }
        }
    }
}
/* ---------------- Giao diện Row  ---------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RowLayoutDetailScreen(navController: NavHostController) {
    DetailScaffold(navController, "Row Layout") {
        Spacer(modifier = Modifier.height(8.dp))
        repeat(4) { rowIndex ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
            ) {
                repeat(3) { colIndex ->
                    Surface(
                        modifier = Modifier.size(width = 90.dp, height = 56.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = if ((rowIndex + colIndex) % 3 == 0) Color(0xFF64B5F6) else Color(0xFFBBDEFB)
                    ) {}
                }
            }
        }
    }
}


/* ---------------- Reusable detail scaffold (TopAppBar + content) ---------------- */
// Giao diện khung giành cho các màn hình chi tiết //
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScaffold(navController: NavHostController, title: String, content: @Composable ColumnScope.() -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, color = Color(0xFF2196F3), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_arrow_right),
                            contentDescription = "Back",
                            modifier = Modifier.size(40.dp),
                            tint = Color.Unspecified // Giữ nguyên màu gốc (xanh dương)
                        )
                    }
                }

            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}
