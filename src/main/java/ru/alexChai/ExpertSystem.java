package ru.alexChai;

import java.util.Scanner;

public class ExpertSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ===== ЛИСТЬЯ (диагнозы) =====
        DecisionNode checkCable =
                new ResultNode("Требуется проверить провод питания и тумблер на блоке питания.");

        DecisionNode noPower =
                new ResultNode("Отсутствует электропитание.");

        DecisionNode psuFault =
                new ResultNode("Неисправен блок питания.");

        DecisionNode motherboardOrPsu =
                new ResultNode("Неисправность материнской платы или блока питания.");

        DecisionNode biosError =
                new ResultNode("Ошибка инициализации оборудования. Требуется расшифровка сигналов BIOS.");

        DecisionNode cpuOrMotherboard =
                new ResultNode("Неисправность материнской платы или процессора.");

        DecisionNode monitorFault =
                new ResultNode("Неисправен монитор или кабель. При наличии дискретной видеокарты проверьте подключение.");

        DecisionNode diskNotDetected =
                new ResultNode("Жесткий диск не определяется. Требуется проверить подключение.");

        DecisionNode bootloaderBroken =
                new ResultNode("Поврежден загрузчик ОС. Требуется восстановление или переустановка ОС.");

        DecisionNode hddFailure =
                new ResultNode("Физическая неисправность накопителя.");

        DecisionNode diskCheck =
                new ResultNode("Требуется проверить диск на наличие ошибок.");

        DecisionNode overheat =
                new ResultNode("Требуется чистка от пыли и замена термопасты.");

        DecisionNode psuFailure =
                new ResultNode("Неисправен блок питания.");

        DecisionNode ramOrDisk =
                new ResultNode("Требуется замена ОЗУ или диска в зависимости от результатов проверки.");

        DecisionNode bsod =
                new ResultNode("Требуется найти решение по коду ошибки синего экрана.");

        DecisionNode stressTest =
                new ResultNode("Требуется нагрузочное тестирование ПК.");

        DecisionNode reinstallApp =
                new ResultNode("Требуется переустановить программу или обратиться к разработчику.");

        DecisionNode systemFiles =
                new ResultNode("Повреждение системных файлов. Требуется проверка диска и ОЗУ.");

        DecisionNode virusClean =
                new ResultNode("Требуется очистка от вирусов или переустановка ОС.");

        DecisionNode chkDskSfc =
                new ResultNode("Требуется проверить жесткий диск на наличие ошибок специализированным ПО, " +
                        "а так же наличие ошибок в системых файлах, напр в WIndows: sfc /scannow");

        DecisionNode upgrade =
                new ResultNode("Требуется апгрейд: увеличение ОЗУ или замена процессора.");

        DecisionNode ok =
                new ResultNode("Все отлично, ПК работает исправно.");

        // ===== ВЕТКИ =====

        DecisionNode socketPower =
                new QuestionNode("Есть ли напряжение в розетке?",psuFault , noPower);

        DecisionNode cableCheck =
                new QuestionNode("Проверен ли провод питания и тумблер включения?",
                        socketPower,
                        checkCable);

        DecisionNode indicators =
                new QuestionNode("Горят ли индикаторы питания на материнской плате?",
                        new QuestionNode("Запускаются ли вентиляторы?",
                                new QuestionNode("Есть ли звуковые сигналы BIOS?",
                                        biosError,
                                        cpuOrMotherboard),
                                motherboardOrPsu),
                        cableCheck);

        DecisionNode image =
                new QuestionNode("Есть ли изображение на экране?",
                        new QuestionNode("Загружается ли операционная система?",
                                new QuestionNode("Работает ли компьютер стабильно?",
                                        new QuestionNode("Возникают ли ошибки в работе программ?",
                                                new QuestionNode("Ошибки связаны с одной программой?",
                                                        reinstallApp,
                                                        systemFiles),
                                                new QuestionNode("Замедлена ли работа системы?",
                                                        new QuestionNode("Достаточно ли ресурсов ОЗУ и ЦП (Свободно >20% и ЦП нагружен <50%)?",
                                                                chkDskSfc,
                                                                new QuestionNode("Есть ли вирусы при проверке антивирусом?",
                                                                        virusClean,
                                                                        upgrade)),
                                                        ok)),
                                        new QuestionNode("Происходят ли самопроизвольные перезагрузки?",
                                                new QuestionNode("Наблюдается ли перегрев компонентов?",
                                                        overheat,
                                                        new QuestionNode("Проверка ОЗУ и диска проходит успешно?",
                                                                psuFailure,
                                                                ramOrDisk)),
                                                new QuestionNode("Появляется ли синий экран?",
                                                        bsod,
                                                        stressTest))),
                                new QuestionNode("Появляется ли сообщение об ошибке загрузки?",
                                        new QuestionNode("В сообщении указано, что диск не найден?",
                                                diskNotDetected,
                                                bootloaderBroken),
                                        new QuestionNode("Слышны ли щелчки HDD?",
                                                hddFailure,
                                                diskCheck))),
                        monitorFault);

        DecisionNode start =
                new QuestionNode("ПК включается?",
                        image,
                        indicators);

        // ===== СТАРТ =====
        System.out.println("Экспертная система диагностики неисправностей ПК\n");
        start.execute(scanner);
    }
}
