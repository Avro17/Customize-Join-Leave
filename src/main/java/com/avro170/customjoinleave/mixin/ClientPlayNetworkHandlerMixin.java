package com.avro170.customizejoinleave.mixin;

import com.avro170.customizejoinleave.CustomizeJoinLeave;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import net.minecraft.text.Text;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {

    private static final String[] BLACKLIST_KEYWORDS = {
            "coreprotect", "-----", "button", "explosion",
            "placed", "removed", "broke", "block", "chest",
            "item", "command", "teleport", "/", "->", "click"
    };

    private static final String[] JOIN_KEYWORDS = {
            "a radjonde l' djeu", "a rejoint la partie", "a rejoint le jeu", "a rejoint lo joc",
            "a s'é inzòppa into gioco", "a se stà jonto al xogo", "a zo bet ouzhpennet d'an c'hoari",
            "ad ludum venit", "aderiu ao jogo", "al è intirat int la partide", "alijiunga na mchezo",
            "aliĝis al la ludo", "anatengapo mu masewera", "ass Spill bäigedrëtt", "at ides a sa partida",
            "at rejóndu lo jeu", "at vënirvn a partida", "bergabung dengan permainan", "birrasattai",
            "ble med i spillet", "coagyrt gys yn stoyl", "csatlakozott a játékhoz", "darapọ̀ sí ẹkó",
            "dołączył do gry", "entrou no jogo", "forbinder til spillet", "galay ciyaaraha", "gekk til leiksins",
            "gick med i spelet", "ha giocato la partita", "has joined", "hat sei Schpiel beigedu",
            "heeft het spel betreden", "het speletjie aangesluit", "hui ʻia i ka pāʻani",
            "i haʻafaʻa i te tapaʻi", "i mas inap long pleim", "im jalamlok ro eo jerbal",
            "ingħamel għall-logħba", "ioineth the game", "is beim spel gans angeslote", "is bie't spèl gekômen",
            "is to't Speel bidragen", "is zum Spui beigtreten", "ist dem Spiel beigetreten", "jan e sona pi musi",
            "je присоединио igru", "je присоединио се игри", "join'd tha gem", "joined the game",
            "joinis la ludo", "jokora sartu zen", "jungiva al ludo", "jyned the gam", "liittyi peliin",
            "liitus mänguga", "lîstikê de beşdarî bû", "melu ing game", "mvccokate e mvnke",
            "nanoko nampitambatra", "naupay karu", "o shumela mutsimboni", "oansluten by it spul",
            "okaa dee ase", "oyuna katıldı", "oyuna qatıldı", "oʻyinga qoʻshildi", "pievienojās spēlei",
            "prijungėsi prie žaidimo", "przyńdoł do gry", "rinne ar an gcluichí", "s'ha unit al joc",
            "s'ha unitschea cun il tgieu", "s-a alăturat jocului", "sa pripojil k hre", "se ha unido al juego",
            "se je priključil igri", "se připojil ke hře", "se unió al juego", "slóð sær at leikinum",
            "soro ojoro", "sumali sa laro", "telah menyertai permainan", "thàinig anns a' gheama",
            "u bashkua me lojën", "ua sumali i le taaloga", "ujoyinde umdlalo", "uniuse ao xogo",
            "vart med i spelet", "wakazvino muchidzidzo", "wayisulele ku mcwadi", "wiikwegamaawin miinawaa",
            "xunióse al xuegu", "ya shiga wasa", "yinjiye mu musambuke", "ymunodd â'r gêm", "yurwas ɣ urar",
            "đã tham gia trò chơi", "ƃɐɯ ǝɥʇ pǝuᴉoɾ", "συμμετείχε στο παιχνίδι", "ба бозӣ пайвастан шуд",
            "далучыўся да гульні", "долучився до гры", "модасо саевтязь", "ойньӧ вӧлі эскӧдз",
            "ойынға қосылды", "оюнга кошулду", "оҥоһуга кииллэ", "присоединился к игре",
            "приєднався до гри", "се придружи на играта", "се присъедини към играта", "уенга кушылды",
            "уйынға ҡушылды", "је припремљена игру", "միացել է խաղին", "האט זיך צוגעלייגט צום שפּיל",
            "הצטרף למשחק", "ئويۇننىڭ قاتارىنى ئىلتىپ،", "انضم إلى اللعبة", "با بازی وارد شد",
            "گیم میں شمولیت اختیار کی", "खेल में शामिल हुआ", "खेलमा सामिल भए", "खेलमे भाग लेलक",
            "खेलेभ्योः पार्थः", "खेळांत सामिल जाले", "खेळाला सामील झाले", "ਖੇਡ ਵਿੱਚ ਸ਼ਾਮਿਲ ਹੋ ਗਿਆ",
            "ଗେମରେ ଯୋଗ ଦେଲେ", "விளையாட்டில் சேர்ந்தார்", "ఆట ఆడటానికి చేరాడు", "ಆಟದೊಂದಿಗೆ ಸೇರಿಕೊಂಡ",
            "ಕೆಲಸಕ್ಕೆ ಸೊಗಸುಕೊಂಡ", "ក្រីឌាវត្ត એક્વીવ್યા", "เข้าร่วมเกม", "ကဲ အစည်း အံ့လုံ",
            "ဂိမ်းသို့ ပါ၀င်ခဲ့သည်", "დაკავშირდა თამაშს", "ወደ ጨዋታ ገብቷል", "ゲームに参加しました",
            "加入了游戏", "加入了遊戲", "加入咗遊戲", "參加了遊戲", "ꯂꯥꯏꯕ ꯑꯃꯥꯌꯇꯝ ꯆꯍꯀꯇꯥ ꯄꯤ", "게임에 참가했습니다"
    };

    private static final String[] LEAVE_KEYWORDS = {
            "a laisseada l' djeu", "a lakaet da an c'hoari", "a lassà ala партida", "a plecat din joc",
            "a quitté la partie", "a quitté le jeu", "a scapà dal xogo", "abandonó el juego",
            "al è partìt de la partide", "amag salida", "at chantadet lo jeu", "atstāja spēli",
            "deixou o xogo", "dh'fhàg an geama", "disconnected", "diwisscorr ow stoyl", "elhagyta a játékot",
            "ferlis fan it spul", "fhág ar an gcluichí", "forladt spillet", "gadawodd y gêm",
            "ha abandonado el juego", "ha deixat la partida", "ha lasciato la partita", "has left",
            "hat das Spiel verlassen", "hatt it geim", "hatt spela lotta", "haʻalele i ka pāʻani",
            "het speletjie verlaat", "hevur læft leikin", "hevur æ farið", "hevur æ farið um tí",
            "hät de spèl ferlooss", "hät s'Spill verlooss", "hät s'Spui vrlåßn", "im jalamlok rwe",
            "je pokинула igru", "je покинула игру", "jokoari irten zen", "ket tua ra ari",
            "lahkus mängust", "left the game", "lîstikê jê bûn", "magterang leiksins", "meninggalkan permainan",
            "mvccokate em mvnke", "nag-alis sa laro", "naiwan sa laro", "ninggal ing game", "niwan nampitandrina",
            "nyumba na mchezo", "opustil hru", "opuszczył grę", "oyundan çıktı", "poistui pelistä",
            "pакідаў гульню", "reliquit ludum", "rời khỏi trò chơi", "saiu do jogo", "salió del xuegu",
            "ude osoro", "umalis sa laro", "verlìss ot spoil", "verlö däs spìl", "wot y tyf",
            "ya bar wasa", "ykwa cem ofi", "ĉesis ludon", "ĝuinis la ludo", "ħallaq mil-logħba",
            "αποχώρησε από το παιχνίδι", "лӧсьӧдчис ойнысь", "напусна играта", "ойныс видчысь",
            "ойындан кеткен", "оюнан кеткен", "покинул игру", "уйындан кеткен", "ушлі з гульні",
            "հեռանցել խաղից", "քար դուրս եկավ", "עזב את המשחק", "بازی را ترک کرد", "غادر اللعبة",
            "खेल छोड़ के गया", "खेल से बाहर निकल गया", "खेळ सोडून गेले", "చేర్లాడు",
            "ಆಟವನ್ನು ತೊರೆದ", "ສະຫາຍຮ້ຳ ເກມ", "မထွက်သွားသည်", "დატოვა თამაშმა", "ゲームを離れました",
            "離開了遊戲", "ꯂꯥꯏꯕ ꯑꯃꯥꯌꯇꯝ ꯀꯠ", "게임을 떠났습니다"
    };

    @ModifyVariable(
            method = "onGameMessage",
            at = @At("HEAD"),
            argsOnly = true
    )
    private GameMessageS2CPacket modifyGameMessagePacket(GameMessageS2CPacket packet) {
        Text original = packet.content();
        if (original == null) return packet;

        String content = original.getString();
        String contentLower = content.toLowerCase();

        for (String keyword : BLACKLIST_KEYWORDS) {
            if (contentLower.contains(keyword)) {
                return packet;
            }
        }

        for (String keyword : JOIN_KEYWORDS) {
            if (content.contains(keyword)) {
                String playerName = extractPlayerName(content);
                Text newText = CustomizeJoinLeave.config.buildJoinMessage(playerName);
                CustomizeJoinLeave.LOGGER.info("Replaced JOIN message for: " + playerName);
                return new GameMessageS2CPacket(newText, packet.overlay());
            }
        }

        for (String keyword : LEAVE_KEYWORDS) {
            if (content.contains(keyword)) {
                String playerName = extractPlayerName(content);
                Text newText = CustomizeJoinLeave.config.buildLeaveMessage(playerName);
                CustomizeJoinLeave.LOGGER.info("Replaced LEAVE message for: " + playerName);
                return new GameMessageS2CPacket(newText, packet.overlay());
            }
        }

        return packet;
    }

    private String extractPlayerName(String message) {
        for (String keyword : JOIN_KEYWORDS) {
            if (message.contains(keyword)) {
                return message.replace(keyword, "").trim();
            }
        }

        for (String keyword : LEAVE_KEYWORDS) {
            if (message.contains(keyword)) {
                return message.replace(keyword, "").trim();
            }
        }

        String[] parts = message.split(" ");
        return parts.length > 0 ? parts[0] : "Player";
    }
}