I'm building a skeleton prototype for a university assignment called MindEase - a Mental Health & Stress Management App for FIT5046. The project is already set up with Jetpack Compose and Navigation dependencies.
Please help me create the following structure:

Create two packages: navigation and screens under com.fit5046.mindease
Create NavGraph.kt in the navigation package with bottom navigation bar linking 4 main screens: Home, Log (Mood Check-in), History, Insights
Create these 8 screen files in the screens package - all skeleton UI only, no functional code needed:

LoginScreen.kt - email + password fields, login button, link to register
RegisterScreen.kt - name, email, password, confirm password fields, register button
HomeScreen.kt - dashboard with welcome card, today's summary, quick check-in button
MoodCheckInScreen.kt - form with mood dropdown, stress RadioButton, sleep Slider, notes field, DatePicker
HistoryScreen.kt - LazyColumn list of mood entry cards with edit/delete options
InsightsScreen.kt - weekly mood trend chart placeholder and summary cards
RelaxationScreen.kt - list of relaxation exercise cards
ProfileScreen.kt - user info, TimePicker for reminder, Switch for notifications


Update MainActivity.kt to use the NavGraph

Use Material3, consistent purple color theme, all comments in English.