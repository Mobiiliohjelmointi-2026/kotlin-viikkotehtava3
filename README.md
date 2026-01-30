MVVM: Model = Task + datalähde, ViewModel = TaskViewModel (omistaa tilan ja funktiot), View = Compose-näkymät (HomeScreen, DetailDialog). UI ei muuta tilaa suoraan, vaan lähettää tapahtumia ViewModelille.

StateFlow: MutableStateFlow<List<Task>> pitää tämän hetken listan, StateFlow annetaan ulos vain lukemista varten. Kun ViewModel päivittää _tasks.value, StateFlow emittoi uuden arvon ja Compose collectAsState() muuttaa sen tilaksi, joka aiheuttaa recompositionin.

Miksi hyödyllinen: Tila säilyy konfiguraatiomuutoksissa, logiikka on erillään UI:sta, yksi totuuden lähde (_tasks), helppo testata, ja Compose-UI pysyy yksinkertaisena (vain collectAsState + callbackit).
