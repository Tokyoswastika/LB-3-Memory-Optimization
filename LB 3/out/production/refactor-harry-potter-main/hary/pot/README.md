Гаррі Поттер перероблений
Зміни:
1.Stream Usage (Використання потоків для сортування/мапінгу),Використовується freqMap.entrySet().stream().sorted(...)
2.Collections (Колекції),"Використовуються List<String> words, Map<String, Long> freqMap, List<String> wordFreqList."
3.Efficient Word Counting Logic (Ефективна логіка підрахунку),"Використовується сучасний collect(Collectors.groupingBy(..., Collectors.counting())), який є швидким і правильним."
4.Text Cleaning Centralized (Централізоване очищення),"Логіка міститься у методі cleanText(), який викликається один раз у main."
5.Apostrophe Support (Підтримка апострофів),Регулярний вираз [^A-Za-z' ] у cleanText зберігає апострофи.
6.Safe Top-N Output (Безпечний вивід Топ-N),"Використовується int limit = Math.min(30, wordFreqList.size()); та for (int i = 0; i < limit; i++), що гарантує безпеку."
