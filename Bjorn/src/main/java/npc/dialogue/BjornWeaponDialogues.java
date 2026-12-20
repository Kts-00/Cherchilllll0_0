package npc.dialogue;

import java.util.ArrayList;
import java.util.List;

import static npc.dialogue.BjornDialogue.Choice;
import static npc.dialogue.BjornDialogue.Node;

public final class BjornWeaponDialogues {

    private BjornWeaponDialogues() {}

    private record Lesson(
        String id,
        String weapon,
        String introduction,
        String demonstration,
        String basicTask,
        String basicHint,
        String basicSuccess,
        String specialTask,
        String specialDemo,
        String specialHint,
        String specialSuccess,
        String signature
    ) {}

    public static List<Node> create() {
        List<Node> nodes = new ArrayList<>();

        Lesson[] lessons = {
            new Lesson("W01", "Меч",
                "Начни с простого. Проведи клинок сбоку, верни с другой стороны. Теперь сверху. Не руби воздух — держи цель перед собой.",
                "Бьёрн показывает обычную серию, затем заряженный выпад.",
                "Попади обычной атакой, затем заряженным выпадом.",
                "Не тянись одной рукой. Подойди и попробуй снова.",
                "Вот. Теперь ты выбираешь удар, а не просто машешь мечом.",
                "Накопи заряд ударами и примени заряженный выпад.",
                "Бьёрн показывает подготовку и выполнение заряженного выпада.",
                "Дай удару приготовиться. Потом отпускай.",
                "Хорошо. Теперь ты знаешь, когда нужен этот выпад.",
                "Vortexstrike"),

            new Lesson("W02", "Одноручный топор",
                "У топора свой ход. Сначала по диагонали вниз. Следующий удар возвращает лезвие снизу.",
                "Бьёрн показывает две обычные диагонали и заряженный боковой удар.",
                "Попади обычным и заряженным ударом.",
                "Теперь задержи замах. Нам нужен другой удар.",
                "Хорошо. Запомни, откуда идёт лезвие.",
                "Подготовь и выполни заряженный боковой удар.",
                "Бьёрн показывает заряженный боковой удар.",
                "Не спеши отпускать замах.",
                "Есть. Теперь ты чувствуешь разницу между ударами.",
                null),

            new Lesson("W04", "Дубина",
                "Сначала сбоку. Теперь подготовь удар сверху. Движение другое — почувствуй разницу.",
                "Бьёрн показывает левый и правый удары, затем заряженный верхний.",
                "Выполни оба варианта по мишени.",
                "Не спеши. Дай замаху закончиться.",
                "Есть. Сила пригодится, когда попадёшь куда хотел.",
                "Подготовь и выполни заряженный верхний удар.",
                "Бьёрн показывает заряженный удар сверху.",
                "Не отпускай удар раньше времени.",
                "Хорошо. Теперь ты различаешь два замаха.",
                null),

            new Lesson("W03", "Булава",
                "Сначала посмотри на замах. Не начинай новый удар, пока не понял, чем кончился первый.",
                "Бьёрн показывает боковые и восходящий удары, затем заряженный вариант.",
                "Выполни один обычный и один заряженный удар.",
                "Подведи цель под удар. Лишний замах тебя не спасёт.",
                "Верно. С таким оружием полезно думать на удар вперёд.",
                "Подготовь и выполни заряженный удар.",
                "Бьёрн показывает заряженный удар булавой.",
                "Сначала закончи замах. Потом повтори.",
                "Есть. Теперь ты контролируешь тяжёлый удар.",
                "Groundslam"),

            new Lesson("W05", "Двуручный меч",
                "Здесь держи обе руки на оружии. Сначала разберём рубящие удары. Потом направишь остриё в цель.",
                "Бьёрн показывает боковые и восходящий удары, затем заряженный укол.",
                "Попади обычной атакой, затем заряженным уколом.",
                "Остриё смотрит мимо. Сначала наведи, потом бей.",
                "Теперь понимаешь разницу между рубить и колоть.",
                "Подготовь и выполни заряженный укол.",
                "Бьёрн показывает заряженный укол.",
                "Не торопись. Сначала направь остриё.",
                "Хорошо. Удар получился точным.",
                null),

            new Lesson("W06", "Двуручный топор",
                "Следи за всем замахом. Куда идёт лезвие — туда и подводи цель.",
                "Бьёрн показывает обычные атаки двуручным топором.",
                "Попади по мишени обычной атакой.",
                "Не начинай издалека. Сначала найди свою дистанцию.",
                "Уже лучше. Теперь каждый замах у тебя с целью.",
                "Выполни подтверждённое особое действие оружия.",
                "Бьёрн показывает Whirlwind на учебных целях.",
                "Следи за движением. Не начинай приём слишком далеко.",
                "Есть. Теперь ты видел, на что способен этот замах.",
                "Whirlwind"),

            new Lesson("W07", "Копьё",
                "Копьём сначала колют. Попади остриём. А бросок попробуем отдельно.",
                "Бьёрн показывает ближний укол, затем заряженный бросок.",
                "Попади ближним уколом.",
                "Подойди ближе. Сначала попробуй остриём.",
                "Вот так. Сначала точность, потом расстояние.",
                "Попади заряженным броском по дальней мишени.",
                "Бьёрн показывает заряженный бросок копья.",
                "Не беда. Возьми следующее копьё. Сначала наведи, потом бросай.",
                "Вот два разных расстояния. Не путай, на каком стоишь.",
                null),

            new Lesson("R03", "Кинжалы",
                "Подойди. Сделай короткую серию и отступи. Стоять перед ответным ударом незачем.",
                "Бьёрн показывает обычную серию, затем Pounce.",
                "Попади обычной атакой, затем используй Pounce.",
                "Ближе. Кинжал за тебя дорогу не пройдёт.",
                "Хорошо. Подошёл, ударил, вышел.",
                "Выполни Pounce по учебной мишени.",
                "Бьёрн показывает особое сближение и атаку.",
                "Теперь подготовь атаку. Смотри, как я сближаюсь.",
                "Верно. Главное — не оставаться на месте.",
                "Razorstrike"),

            new Lesson("R01", "Лук",
                "Сначала отпусти тетиву рано. Потом натяни сильнее. Смотри, как летят стрелы.",
                "Бьёрн показывает короткое и более полное натяжение.",
                "Попади слабее натянутым выстрелом, затем более сильным.",
                "Подержи ещё. Теперь отпускай.",
                "Теперь ты чувствуешь выстрел. Выбирай, когда спешить, а когда натянуть.",
                "Используй штатную особую атаку лука, если она доступна.",
                "Бьёрн показывает Volley.",
                "Проверь стрелы. С пустым колчаном прицел не поможет.",
                "Хорошо. Теперь ты видел особый выстрел лука.",
                "Volley"),

            new Lesson("R02", "Арбалет",
                "Здесь следи за запасом выстрелов. Опустел — сначала перезаряди, потом продолжай.",
                "Бьёрн показывает выстрелы, перезарядку и следующий выстрел.",
                "Попади, перезаряди арбалет и попади ещё раз.",
                "Пусто. Перезаряди. Я подожду.",
                "Есть. Теперь и выстрел, и перезарядка у тебя под контролем.",
                "Выполни перезарядку и следующий точный выстрел.",
                "Бьёрн показывает порядок перезарядки.",
                "Не торопись выпускать следующий. Наведи заново.",
                "Хорошо. Теперь ты контролируешь запас выстрелов.",
                "Big Arrow"),

            new Lesson("M01", "Посох",
                "Направь посох в мишень. Сначала один выстрел. Дальше разберёмся, что умеет именно этот.",
                "Бьёрн показывает подтверждённый обычный снаряд учебного посоха.",
                "Попади подтверждённым снарядом по мишени.",
                "Держи мишень перед собой. Ещё раз.",
                "Попал. Теперь знаешь, что выпускаешь и куда.",
                null,
                null,
                null,
                null,
                null)
        };

        for (Lesson lesson : lessons) {
            addLesson(nodes, lesson);
        }

        addShieldLesson(nodes);
        return List.copyOf(nodes);
    }

    private static void addLesson(List<Node> nodes, Lesson lesson) {
        String id = lesson.id();
        String offer = id + "_offer";
        String demo = id + "_demo_basic";
        String attempt = id + "_try_basic";
        String hint = id + "_basic_hint";
        String specialOffer = id + "_offer_special";
        String specialDemo = id + "_demo_special";
        String specialTry = id + "_try_special";
        String specialHint = id + "_special_hint";
        String done = id + "_weapon_done";

        nodes.add(node(offer, lesson.weapon(), lesson.introduction(),
            choice("Покажи", demo),
            choice("Попробую сам", attempt),
            choice("Другое оружие", "b_select")));

        nodes.add(node(demo, "Бьёрн", lesson.demonstration(),
            choice("Теперь попробую", attempt),
            choice("Покажи ещё раз", demo),
            choice("Другое оружие", "b_select")));

        nodes.add(node(attempt, "Бьёрн", lesson.basicTask(),
            choice("Попал", lesson.specialTask() == null ? done : specialOffer),
            choice("Промахнулся", hint),
            choice("Пока не получается", hint),
            choice("Другое оружие", "b_select")));

        nodes.add(node(hint, "Бьёрн", lesson.basicHint(),
            choice("Повторить", attempt),
            choice("Покажи ещё раз", demo),
            choice("Другое оружие", "b_select")));

        if (lesson.specialTask() != null) {
            nodes.add(node(specialOffer, "Бьёрн",
                "Теперь разберём особое действие этого оружия.",
                choice("Покажи ещё раз", specialDemo),
                choice("Попробую", specialTry),
                choice("Другое оружие", "b_select")));

            nodes.add(node(specialDemo, "Бьёрн", lesson.specialDemo(),
                choice("Теперь попробую", specialTry),
                choice("Покажи ещё раз", specialDemo),
                choice("Другое оружие", "b_select")));

            nodes.add(node(specialTry, "Бьёрн", lesson.specialTask(),
                choice("Получилось", done),
                choice("Не получилось", specialHint),
                choice("Обычная атака вместо особой", specialHint),
                choice("Другое оружие", "b_select")));

            nodes.add(node(specialHint, "Бьёрн", lesson.specialHint(),
                choice("Повторить", specialTry),
                choice("Покажи ещё раз", specialDemo),
                choice("Другое оружие", "b_select")));
        }

        List<Choice> doneChoices = new ArrayList<>();
        doneChoices.add(choice("Останусь с этим", "b_class_confirm"));
        doneChoices.add(choice("Попробую другое", "b_select"));

        if (lesson.signature() != null) {
            doneChoices.add(choice("Что ещё умеет?", id + "_signature_offer"));

            nodes.add(node(id + "_signature_offer", "Бьёрн",
                "У этого оружия есть особая атака — " + lesson.signature() + ". Сначала покажу.",
                choice("Покажи", id + "_signature_demo"),
                choice("Попробую сам", id + "_signature_charge"),
                choice("Другое оружие", "b_select")));

            nodes.add(node(id + "_signature_demo", "Бьёрн",
                "Бьёрн демонстрирует " + lesson.signature() + ".",
                choice("Теперь попробую", id + "_signature_charge"),
                choice("Покажи ещё раз", id + "_signature_demo")));

            nodes.add(node(id + "_signature_charge", "Бьёрн",
                "Попадай по мишени и следи за зарядом особой атаки.",
                choice("Заряд готов", id + "_signature_ready"),
                choice("Промахнулся", id + "_signature_charge")));

            nodes.add(node(id + "_signature_ready", "Бьёрн",
                "Вот, загорелось. Направь на мишень и используй особую атаку.",
                choice("Применить", id + "_signature_try")));

            nodes.add(node(id + "_signature_try", "Бьёрн",
                "Примени особую атаку " + lesson.signature() + " по мишени.",
                choice("Попал", id + "_signature_done"),
                choice("Ушло мимо", id + "_signature_charge"),
                choice("Использовал обычную атаку", id + "_signature_ready")));

            nodes.add(node(id + "_signature_done", "Бьёрн",
                "Есть. Обычными ударами подготовил особый приём и сам выбрал момент. Запомни это.",
                choice("Продолжить", "b_class_confirm")));
        }

        String completionText = lesson.specialSuccess() != null
            ? lesson.specialSuccess()
            : lesson.basicSuccess();
        nodes.add(new Node(done, "Бьёрн", completionText, doneChoices));
    }

    private static void addShieldLesson(List<Node> nodes) {
        nodes.add(node("T_SHIELD_offer", "Бьёрн",
            "Теперь щит. Покажу, как встретить удар, и попробуешь сам.",
            choice("Покажи", "T_SHIELD_demo"),
            choice("Попробую", "T_SHIELD_try"),
            choice("Другое оружие", "b_select")));

        nodes.add(node("T_SHIELD_demo", "Бьёрн",
            "Бьёрн показывает фронтальную защиту от контролируемого удара, затем опускает щит и отвечает оружием.",
            choice("Теперь попробую", "T_SHIELD_try"),
            choice("Покажи ещё раз", "T_SHIELD_demo")));

        nodes.add(node("T_SHIELD_try", "Бьёрн",
            "Повернись ко мне. Подними щит перед ударом. Потом опусти — не держи его без нужды.",
            choice("Успешно заблокировал и ответил", "T_SHIELD_done"),
            choice("Повернулся спиной", "T_SHIELD_hint"),
            choice("Не получилось", "T_SHIELD_hint")));

        nodes.add(node("T_SHIELD_hint", "Бьёрн",
            "На меня смотри. Щит впереди, а удар пришёл сзади.",
            choice("Повторить", "T_SHIELD_try"),
            choice("Показать ещё раз", "T_SHIELD_demo")));

        nodes.add(node("T_SHIELD_done", "Бьёрн",
            "Так держат проход. Встретил удар — нашёл время ответить.",
            choice("Продолжить", "b_class_confirm")));
    }

    private static Node node(String id, String speaker, String text, Choice... choices) {
        return new Node(id, speaker, text, List.of(choices));
    }

    private static Choice choice(String text, String next) {
        return new Choice(text, next);
    }
}
