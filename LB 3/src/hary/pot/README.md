LB 3 Memory optimization
Зміни:
Функціональність,Попередня Реалізація (з BufferedReader),Поточна Реалізація (з Files.lines())
Читання Файлу,Використовувався try-with-resources блок з BufferedReader для читання файлу порівняно повільно по рядках.,"Використовується try-with-resources блок з Files.lines(Path), який повертає Stream<String> для більш декларативної та потенційно швидшої обробки (хоча й може мати трохи більші накладні витрати пам'яті)."
Мапа Частот,"Використовувався TreeMap (менше пам'яті, повільніше).","Використовується HashMap (швидше, але може використовувати більше пам'яті)."
Розбиття та Нормалізація,Обробка рядка та розбиття на слова відбувалося всередині циклу while ((line = br.readLine()) != null).,Обробка рядка та розбиття на слова відбувається всередині методу lines.forEach(line -> ...) із застосуванням SPLIT_PATTERN.split(line.toLowerCase(Locale.ROOT)).
Сортування,"Сортування виконувалося через stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())....",Сортування покращено додаванням вторинного критерію: comparingByValue(Comparator.reverseOrder()).thenComparing(Map.Entry.comparingByKey()) для стабільного порядку слів з однаковою частотою.
Шлях до Файлу,"Шлях до файлу був жорстко закодований у try (BufferedReader br = Files.newBufferedReader(Path.of(""...""))).","Шлях винесено у статичну константу private static final Path FILE_PATH = Path.of(""..."") для зручності обслуговування."

Результат:
![before.png](../../../../../../before.png)
![After.png](../../../../../../After.png)