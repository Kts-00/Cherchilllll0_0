package npc.dialogue;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class BjornDialogue {

    public record Choice(String text, String nextNodeId) {
        public Choice {
            Objects.requireNonNull(text, "Choice text cannot be null");
            Objects.requireNonNull(nextNodeId, "Next node ID cannot be null");
        }
    }

    public record Node(String id, String speaker, String text, List<Choice> choices) {
        public Node {
            Objects.requireNonNull(id);
            Objects.requireNonNull(speaker);
            Objects.requireNonNull(text);
            choices = List.copyOf(choices);
        }
    }

    private final Map<String, Node> nodes = new LinkedHashMap<>();
    private String startNodeId;

    public BjornDialogue() {
        registerDefaults();
        for (Node node : BjornWeaponDialogues.create()) {
            addNode(node);
        }
    }

    private void registerDefaults() {
        addNode(new Node(
            "b_intro",
            "Бьёрн",
            "Подходи. Сначала найдём оружие, с которым тебе удобно. Потом посмотрим, что ты с ним умеешь.",
            List.of(
                new Choice("Хочу попробовать разное", "b_select"),
                new Choice("Уже знаю, что хочу", "b_select"),
                new Choice("Не хочу проходить обучение", "skip_confirm")
            )
        ));

        addNode(new Node(
            "b_select",
            "Бьёрн",
            "Выбирай стойку. Можно сменить оружие — до конца урока ты ничем не связан.",
            List.of(
                new Choice("Танк", "b_roles"),
                new Choice("Воин", "b_roles"),
                new Choice("Ловкач", "b_roles"),
                new Choice("Маг", "b_roles")
            )
        ));

        addNode(new Node(
            "b_roles",
            "Бьёрн",
            "Со щитом учишься встречать удар. Воин ищет момент для своего. Ловкач играет расстоянием и движением. Маг направляет силу через посох.",
            List.of(
                new Choice("Продолжить", "b_weapon_offer")
            )
        ));

        addNode(new Node(
            "b_weapon_offer",
            "Бьёрн",
            "Выбери оружие для тренировки.",
                List.of(
    new Choice("Меч", "W01_offer"),
    new Choice("Одноручный топор", "W02_offer"),
    new Choice("Дубина", "W04_offer"),
    new Choice("Булава", "W03_offer"),
    new Choice("Двуручный меч", "W05_offer"),
    new Choice("Двуручный топор", "W06_offer"),
    new Choice("Копьё", "W07_offer"),
    new Choice("Кинжалы", "R03_offer"),
    new Choice("Лук", "R01_offer"),
    new Choice("Арбалет", "R02_offer"),
    new Choice("Посох", "M01_offer"),
    new Choice("Щит", "T_SHIELD_offer"),
    new Choice("Пока закончим", "skip_confirm")
)
        ));

        addNode(new Node(
            "skip_confirm",
            "Бьёрн",
            "Отказаться от оставшегося обучения? Неполученные учебные награды пропадут. Основные задания и арена останутся доступны.",
            List.of(
                new Choice("Продолжить обучение", "b_intro"),
                new Choice("Подтвердить отказ", "b_skipped")
            )
        ));

        addNode(new Node(
            "b_skipped",
            "Бьёрн",
            "Хорошо. Решение твоё. Основные задания остаются доступны.",
            List.of()
        ));

        addNode(new Node(
            "b_tavern",
            "Бьёрн",
            "Уже со своим оружием. Хорошо. Теперь дело за стенами — на этот раз мишени будут отвечать.",
            List.of(
                new Choice("Что нужно сделать?", "b_skeletons")
            )
        ));

        addNode(new Node(
            "b_skeletons",
            "Бьёрн",
            "Иди к порталу на спавне. Выбери, куда отправишься, и поищи скелетов. Победишь десять — возвращайся ко мне.",
            List.of(
                new Choice("Готов", "b_portal"),
                new Choice("Напомни мой приём", "b_skeletons"),
                new Choice("Ещё подготовлюсь", "b_tavern")
            )
        ));

        addNode(new Node(
            "b_portal",
            "Бьёрн",
            "Подойди к порталу на спавне. Направление выберешь сам.",
            List.of(
                new Choice("Понятно", "b_destination")
            )
        ));

        addNode(new Node(
            "b_destination",
            "Бьёрн",
            "Выбери направление в меню портала. Когда окажешься в новом месте, начинай поиски.",
            List.of(
                new Choice("Понятно", "b_search")
            )
        ));

        addNode(new Node(
            "b_search",
            "Бьёрн",
            "Найди скелетов и будь внимателен. Не обязательно зачищать весь лагерь.",
            List.of()
        ));

        addNode(new Node(
            "b_report",
            "Бьёрн",
            "Справился. На полигоне показал приём, а здесь сам выбрал, когда его применить.",
            List.of(
                new Choice("Что дальше?", "b_final")
            )
        ));

        addNode(new Node(
            "b_final",
            "Бьёрн",
            "Вводное обучение закончено. Хочешь работу — заглядывай ко мне. А сейчас оглядись: дальше дорогу выбираешь сам.",
            List.of()
        ));

        startNodeId = "b_intro";
    }

    public void addNode(Node node) {
        Objects.requireNonNull(node);

        if (nodes.containsKey(node.id())) {
            throw new IllegalArgumentException("Duplicate dialogue node: " + node.id());
        }

        nodes.put(node.id(), node);
    }

    public Node getNode(String nodeId) {
        Node node = nodes.get(nodeId);

        if (node == null) {
            throw new IllegalArgumentException("Unknown dialogue node: " + nodeId);
        }

        return node;
    }

    public String getStartNodeId() {
        return startNodeId;
    }

    public void setStartNodeId(String startNodeId) {
        getNode(startNodeId);
        this.startNodeId = startNodeId;
    }

    public Map<String, Node> getNodes() {
        return Collections.unmodifiableMap(nodes);
    }

    public String choose(String currentNodeId, int choiceIndex) {
        Node node = getNode(currentNodeId);

        if (choiceIndex < 0 || choiceIndex >= node.choices().size()) {
            throw new IndexOutOfBoundsException("Invalid choice index: " + choiceIndex);
        }

        String nextNodeId = node.choices().get(choiceIndex).nextNodeId();
        getNode(nextNodeId);

        return nextNodeId;
    }
}
