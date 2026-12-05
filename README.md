<div align="center">
<h1 style="color: #FFD700">⛑️   <i><b>   𝐀𝐈𝐃𝐢𝐪𝐮𝐞𝐭𝐭𝐞   </b></i>   🧰</h1>

<br>
<img src="screenshots/game_title.gif" alt="AIDiquette title screen animation" width="1000">
<br>

<h3><b><i>Learn it. Live it. Save a life.</i></b> 🩸🚑</h3>

**Your interactive first aid simulator game.**

<br>

<b>CS 2103</b><br>
Jovero, Kurt Russell M.<br>
Liceralde, Victoria Nicole I.<br>
Reña, Aronne Josh M.

</div>

## ⛨ ┊ 𝑶𝑽𝑬𝑹𝑽𝑰𝑬𝑾

<div align="justify">
✙ <b>AIDiquette</b> is an interactive game application designed to teach users the proper procedures for first aiding injured people. It challenges players to complete 3 levels of emergency scenarios to test their first aid knowledge and skills. Upon successfully finishing all levels, the game rewards the player with a Certificate of Completion. The project demonstrates the practical use of game logic, state management, and Object-oriented programming concepts such as encapsulation, inheritance, and polymorphism, alongside proper file handling and modular design.
  
</div>
<br>

⛑️𝓟𝓵𝓪𝔂𝓮𝓻𝓼 𝓬𝓪𝓷:<br>
➕ Play through 3 challenging levels simulating real-life first aid scenarios.<br>
🩺 Learn and apply the proper steps to aid injured people.<br>
🏆 Earn a Certificate of Completion by finishing all levels.<br>
📜 Click the in-game button to view and claim your well-earned certificate

<br>


## ❤️ ┊ 𝐅𝐞𝐚𝐭𝐮𝐫𝐞𝐬

- Scenario-based gameplay with 2D pixel-art visuals
- Three difficulty modes, each with its own emergency scenario
- A guide character who gives indirect hints
- Heart (life) system with a retry option
- Immediate feedback after every choice
- Multiple-choice buttons for simple, easy controls
- Certificate of completion after finishing a scenario
- Built with Object-Oriented Programming in Java

<br>


## 🎮  𝐒𝐀𝐌𝐏𝐋𝐄 𝐆𝐀𝐌𝐄𝐏𝐋𝐀𝐘  ▰▰▰▱
<table align="center" border="1" cellpadding="10" cellspacing="0" style="border-collapse: collapse; text-align: center; width: 100%;">
  <tr>
    <td align="center" width="50%" style="vertical-align: top;">
      <b>Title Screen</b><br><br>
      <img src="screenshots/menu_screen.jpg" width="400" alt="Title screen" style="max-width: 100%; border-radius: 10px;">
    </td>
    <td align="center" width="50%" style="vertical-align: top;">
      <b>Gender Screen</b><br><br>
      <img src="screenshots/gender_screen.jpg" width="400" alt="Gender screen" style="max-width: 100%; border-radius: 10px;">
    </td>
  </tr>
  <tr>
    <td align="center" style="vertical-align: top;">
      <b>Set Up Screen</b><br><br>
      <img src="screenshots/setup_screen.jpg" width="400" alt="Set up screen" style="max-width: 100%; border-radius: 10px;">
    </td>
    <td align="center" style="vertical-align: top;">
      <b>Mode Screen</b><br><br>
      <img src="screenshots/mode_screen.jpg" width="400" alt="Mode screen" style="max-width: 100%; border-radius: 10px;">
    </td>
  </tr>
  <tr>
    <td align="center" style="vertical-align: top;">
      <b>Gameplay Screen</b><br><br>
      <img src="screenshots/game_screen.jpg" width="400" alt="Gameplay screen" style="max-width: 100%; border-radius: 10px;">
    </td>
    <td align="center" style="vertical-align: top;">
      <b>Certificate Screen</b><br><br>
      <img src="screenshots/certificate_screen.jpg" width="400" alt="Certificate screen" style="max-width: 100%; border-radius: 10px;">
    </td>
  </tr>
</table>
<br>


## ♨ ┊ 𝑱𝒂𝒗𝒂 𝒂𝒏𝒅 𝑶𝑶𝑷 𝑪𝒐𝒏𝒄𝒆𝒑𝒕𝒔 𝑨𝒑𝒑𝒍𝒊𝒆𝒅

<table>
  <tr>
    <th width="22%">Concept</th>
    <th>How AIDiquette uses it</th>
  </tr>
  <tr>
    <td><b>𝐄𝐧𝐜𝐚𝐩𝐬𝐮𝐥𝐚𝐭𝐢𝐨𝐧</b></td>
    <td><code>Player</code> and <code>Patient</code> keep their data <code>private</code>. Other classes can only change it through methods.</td>
  </tr>
  <tr>
    <td><b>𝐀𝐛𝐬𝐭𝐫𝐚𝐜𝐭𝐢𝐨𝐧</b></td>
    <td><code>Scenario</code> and <code>Screen</code> are abstract. They say what each case or screen must have, and the child classes supply the details.</td>
  </tr>
  <tr>
    <td><b>𝐈𝐧𝐡𝐞𝐫𝐢𝐭𝐚𝐧𝐜𝐞</b></td>
    <td>Three scenarios extend <code>Scenario</code>, eight screens extend <code>Screen</code>, and <code>InvalidInputException</code> extends <code>Exception</code>.</td>
  </tr>
  <tr>
    <td><b>𝐏𝐨𝐥𝐲𝐦𝐨𝐫𝐩𝐡𝐢𝐬𝐦</b></td>
    <td>The game calls the same methods on every scenario and screen, and each one responds in its own way.</td>
  </tr>
  <tr>
    <td><b>𝐄𝐱𝐜𝐞𝐩𝐭𝐢𝐨𝐧 𝐇𝐚𝐧𝐝𝐥𝐢𝐧𝐠</b></td>
    <td>Wrong input throws a custom exception, and unreadable files are caught so the game keeps running.</td>
  </tr>
  <tr>
    <td><b>𝐀𝐫𝐫𝐚𝐲𝐬 / 𝐃𝐚𝐭𝐚 𝐇𝐚𝐧𝐝𝐥𝐢𝐧𝐠</b></td>
    <td>Arrays and lists store the scenarios, questions, answer choices, hint lines and heart icons.</td>
  </tr>
</table>

<h3>💊 𝑬𝒏𝒄𝒂𝒑𝒔𝒖𝒍𝒂𝒕𝒊𝒐𝒏</h3>
<p><i><code>entity/Player.java</code></i>: the hearts are private, so they can only change through <code>loseHeart()</code> and <code>resetHearts()</code>, and never go below zero.</p>
<pre><code>public class Player {
    public static final int MAX_HEARTS = 5;

    private String name = "";
    private int hearts = MAX_HEARTS;

    public int getHearts() { return hearts; }

    // takes away one heart, but never goes below zero
    public void loseHeart() { if (hearts &gt; 0) hearts--; }

    public boolean isAlive() { return hearts &gt; 0; }
}</code></pre>

<h3>🔎 𝑨𝒃𝒔𝒕𝒓𝒂𝒄𝒕𝒊𝒐𝒏</h3>
<p><i><code>scenario/Scenario.java</code></i>: every case must write its own version of these three methods.</p>
<pre><code>public abstract class Scenario {
    abstract String getSituationText();
    abstract Patient setupPatient();
    abstract List&lt;Question&gt; getQuestions();
}</code></pre>
<p><i><code>screens/Screen.java</code></i>: every screen must build its own content.</p>
<pre><code>public abstract class Screen extends JPanel {
    public abstract void buildScreen();
}</code></pre>

<h3>🔗 𝑰𝒏𝒉𝒆𝒓𝒊𝒕𝒂𝒏𝒄𝒆</h3>
<p><i><code>scenario/BurnScenario.java</code></i> and <i><code>screens/ModeScreen.java</code></i>: the children reuse everything from the parent and add their own parts.</p>
<pre><code>public class BurnScenario extends Scenario {
    public BurnScenario() {
        super("Level 1: The Kitchen Accident", new Color(0xFF8C1A));
    }
}

public class ModeScreen extends Screen {
    public ModeScreen(GameFrame f) { super(f); }
}

public class InvalidInputException extends Exception {
    public InvalidInputException(String message) { super(message); }
}</code></pre>

<h3>✨ 𝑷𝒐𝒍𝒚𝒎𝒐𝒓𝒑𝒉𝒊𝒔𝒎</h3>
<p><i><code>scenario/Scenario.java</code></i>: <code>load()</code> works for any scenario, but each one returns its own situation, patient and questions.</p>
<pre><code>void load() {
    situationText = getSituationText();
    patient = setupPatient();
    questions = getQuestions();
}</code></pre>
<p><i><code>scenario/BurnScenario.java</code></i>: the Burn case overrides the abstract method (the other two cases override it differently).</p>
<pre><code>@Override
Patient setupPatient() {
    return new Patient("Aling Rosa", "Hot oil burn", "chef",
                       "My hand... it's burning! Please help me!");
}</code></pre>
<p><i><code>main/GameFrame.java</code></i>: every screen is stored as a <code>Screen</code>, so the window treats all eight the same way.</p>
<pre><code>reg("title", new TitleScreen(this));
reg("levels", new ModeScreen(this));
reg("game", new GameScreen(this));
reg("result", new ResultScreen(this));</code></pre>

<h3>🚨 𝑬𝒙𝒄𝒆𝒑𝒕𝒊𝒐𝒏 𝑯𝒂𝒏𝒅𝒍𝒊𝒏𝒈</h3>
<p><i><code>exception/InvalidInputException.java</code> and <code>screens/SetupScreen.java</code></i>: an empty name or an age that isn't a whole number from 8 to 80 throws the custom exception, and the player sees a friendly message.</p>
<pre><code>static int checkAge(String text) throws InvalidInputException {
    int years;
    try {
        years = Integer.parseInt(text.trim());
    } catch (NumberFormatException ex) {
        throw new InvalidInputException("Please type your age as a whole number.");
    }
    if (years &lt; 8 || years &gt; 80) throw new InvalidInputException("Age must be from 8 to 80.");
    return years;
}</code></pre>
<pre><code>try {
    String playerName = checkName(name.getText());
    int playerAge = checkAge(age.getText());
    ...
} catch (InvalidInputException ex) {
    JOptionPane.showMessageDialog(frame, ex.getMessage());
}</code></pre>
<p><i><code>util/ImageLoader.java</code></i>: a picture that can't be read is reported, and the game keeps running.</p>
<pre><code>try {
    if (data != null) img = ImageIO.read(new ByteArrayInputStream(data));
} catch (IOException ex) {
    System.err.println("Could not load picture " + name + ": " + ex.getMessage());
}</code></pre>

<h3>🗂️ 𝑨𝒓𝒓𝒂𝒚𝒔 / 𝑫𝒂𝒕𝒂 𝑯𝒂𝒏𝒅𝒍𝒊𝒏𝒈</h3>
<p><i><code>mechanics/GameManager.java</code></i>: an array holds the three scenarios, and the chosen mode picks one.</p>
<pre><code>private final Scenario[] scenarios = {
    new BurnScenario(), new OpenWoundScenario(), new BrokenBoneScenario()
};

currentScenario = scenarios[n - 1];</code></pre>
<p><i><code>screens/GameScreen.java</code></i>: an array holds the picture name of each heart on screen.</p>
<pre><code>private final String[] heartIcons = new String[total];

for (int i = 0; i &lt; total; i++) {
    heartIcons[i] = i &lt; full ? Art.HEART_FULL : Art.HEART_EMPTY;
}</code></pre>
<p><i><code>entity/HintCharacter.java</code></i>: an array holds Lola Pilar's hint lines.</p>
<pre><code>private final String[] hintLines = {
    "Hmm... think about what the body really needs right now.",
    "Easy, dear. Panic hurts them more than it helps.",
    "When you're unsure, do nothing that could cause more harm."
};</code></pre>

<br>


<h2 id="structure">🛠️ 𝑷𝒓𝒐𝒈𝒓𝒂𝒎 𝑺𝒕𝒓𝒖𝒄𝒕𝒖𝒓𝒆</h2>

<table>
  <tr>
    <th>Folder</th>
    <th>Classes</th>
    <th>Purpose</th>
  </tr>
  <tr>
    <td><code>main</code></td>
    <td>Main, GameFrame</td>
    <td>Starts the game and holds the window</td>
  </tr>
  <tr>
    <td><code>screens</code></td>
    <td>Screen, TitleScreen, GenderScreen, SetupScreen, ModeScreen, ProcedureScreen, SituationScreen, GameScreen, ResultScreen</td>
    <td>Everything the player sees</td>
  </tr>
  <tr>
    <td><code>scenario</code></td>
    <td>Scenario, BurnScenario, OpenWoundScenario, BrokenBoneScenario</td>
    <td>The three cases</td>
  </tr>
  <tr>
    <td><code>entity</code></td>
    <td>Player, Patient, HintCharacter</td>
    <td>The characters and their data</td>
  </tr>
  <tr>
    <td><code>mechanics</code></td>
    <td>GameManager, Question, Line</td>
    <td>Game rules and dialogue</td>
  </tr>
  <tr>
    <td><code>ui</code></td>
    <td>Theme, PixelButton, Sprites, Art, Stage, CertificatePanel, ThanksPanel</td>
    <td>Drawing and look</td>
  </tr>
  <tr>
    <td><code>util</code></td>
    <td>ImageLoader, SoundPlayer</td>
    <td>Pictures and sounds</td>
  </tr>
  <tr>
    <td><code>exception</code></td>
    <td>InvalidInputException</td>
    <td>Custom exception for wrong input</td>
  </tr>
</table>

<pre><code>AIDiquette
├─ assets/        pixel art and optional WAV sounds (built-in sounds play if none are added)
├─ docs/          proposal paper and UML diagram
├─ screenshots/   pictures for README.md
└─ src/           source code (folders above)</code></pre>

<br>


<h2 id="run">🖥️ 𝐇𝐨𝐰 𝐭𝐨 𝐑𝐮𝐧 𝐭𝐡𝐞 𝐏𝐫𝐨𝐠𝐫𝐚𝐦</h2>

<p><b>Requirement:</b> Java Development Kit (JDK). Open a terminal in the project folder (the one containing <code>src</code> and <code>assets</code>).</p>

<table>
  <tr>
    <th width="15%">Step</th>
    <th>Windows (PowerShell)</th>
    <th>Mac / Linux</th>
  </tr>
  <tr>
    <td><b>1. Compile</b></td>
    <td><pre><code>javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName</code></pre></td>
    <td><pre><code>javac -d out $(find src -name "*.java")</code></pre></td>
  </tr>
  <tr>
    <td><b>2. Run</b></td>
    <td colspan="2" align="center"><pre><code>java -cp out main.Main</code></pre></td>
  </tr>
</table>
<br>


## 📊 𝑼𝑴𝑳 𝑫𝒊𝒂𝒈𝒓𝒂𝒎

[![AIDiquette UML Diagram](docs/UML_Diagram.png)](docs/UML_Diagram.png)

*Click the diagram to open it full size.*

<br>

## 𝑷𝒓𝒐𝒋𝒆𝒄𝒕 𝑳𝒊𝒎𝒊𝒕𝒂𝒕𝒊𝒐𝒏𝒔

- **Only three injury types:** Burned skin, open wound, and broken bone. Other emergencies are not covered.
- **One scenario per difficulty level:** Each mode has a single fixed case, so replaying it repeats the same steps.
- **Simplified first aid procedures:** The steps are basic and shortened for gameplay. They don't cover every real-life variation.
- **Not a replacement for formal training:** The game supports learning but does not certify anyone in first aid. The Certificate of Completion only shows that the player finished the game. It is not an official first aid certification.
- **Multiple-choice only:** Players pick from buttons and cannot type commands, perform physical actions, or improvise.
<br>

## ⚚ 𝑪𝒐𝒏𝒕𝒓𝒊𝒃𝒖𝒕𝒐𝒓𝒔
<div align="center" style="margin-bottom: 15px;">
  <h3 style="border-bottom: none; margin-bottom: 5px; color: #ffffff;">𝒏𝒐𝒓𝑴𝑬'𝒔</h3>
</div>

<table align="center" border="1" cellpadding="10" cellspacing="0" style="border-collapse: collapse; width: 100%; text-align: center;">
  <tr>
    <td width="33%" align="center" style="text-align: center; vertical-align: middle;">
      <img src="screenshots/nicole.jpg" alt="Victoria Nicole Liceralde" width="130" height="130" style="object-fit: cover; border-radius: 10px; display: block; margin: 0 auto;">
    </td>
    <td width="33%" align="center" style="text-align: center; vertical-align: middle;">
      <img src="screenshots/kurt.jpg" alt="Kurt Russell Jovero" width="130" height="130" style="object-fit: cover; border-radius: 10px; display: block; margin: 0 auto;">
    </td>
    <td width="33%" align="center" style="text-align: center; vertical-align: middle;">
      <img src="screenshots/aronne.jpg" alt="Aronne Josh Reña" width="130" height="130" style="object-fit: cover; border-radius: 10px; display: block; margin: 0 auto;">
    </td>
  </tr>
  <tr>
    <td align="center" style="text-align: center; vertical-align: middle;">
      <b>Victoria Nicole Liceralde</b>&nbsp;
      <a href="https://github.com/Nicoletttt" target="_blank" title="Victoria's GitHub">
        <img src="https://github.githubassets.com/images/modules/logos_page/GitHub-Mark.png" alt="GitHub" width="20" height="20" style="vertical-align: middle;">
      </a>
    </td>
    <td align="center" style="text-align: center; vertical-align: middle;">
      <b>Kurt Russell Jovero</b>&nbsp;
      <a href="https://github.com/joverokurtrussell-lgtm" target="_blank" title="Kurt's GitHub">
        <img src="https://github.githubassets.com/images/modules/logos_page/GitHub-Mark.png" alt="GitHub" width="20" height="20" style="vertical-align: middle;">
      </a>
    </td>
    <td align="center" style="text-align: center; vertical-align: middle;">
      <b>Aronne Josh Reña</b>&nbsp;
      <a href="https://github.com/Klaus-19" target="_blank" title="Aronne's GitHub">
        <img src="https://github.githubassets.com/images/modules/logos_page/GitHub-Mark.png" alt="GitHub" width="20" height="20" style="vertical-align: middle;">
      </a>
    </td>
  </tr>
  <tr>
    <td align="center" style="font-size: 0.9em; text-align: center; vertical-align: top;">
      Coding, Game Testing, In-game<br>Visual Design, Sprite Animation
    </td>
    <td align="center" style="font-size: 0.9em; text-align: center; vertical-align: top;">
      Coding, Game Testing, In-game<br>Visual Design, Visual Design Draft
    </td>
    <td align="center" style="font-size: 0.9em; text-align: center; vertical-align: top;">
      Coding, Game Testing, In-game<br>Dialogue, Audio Editing
    </td>
  </tr>
</table>

<br>

## 🙏 𝑨𝒄𝒌𝒏𝒐𝒘𝒍𝒆𝒅𝒈𝒆𝒎𝒆𝒏𝒕
<div align="justify">
  We extend our profound gratitude to our Object-Oriented Programming (CS 2103) instructor, <b>Ms. Fatima Marie Agdon, MSCS</b>, for her invaluable mentorship and unwavering support throughout this project. Her expertise and guidance were instrumental in helping us navigate complex technical challenges and bring our vision to life. We also extend our deepest appreciation to the <b>norME's</b> team. This project is a testament to our collective synergy and relentless dedication—from meticulously crafting the pixel art, patient sprites, and injury animations to debugging the game logic and refining the user interface for an immersive gameplay experience.

</div>



<br>
<br>

<div align="center" style="margin-bottom: 15px;">
  <h3 style="border-bottom: none; margin-bottom: 5px; color: #ffffff;">⛑️ 𝐀𝐈𝐃𝐢𝐪𝐮𝐞𝐭𝐭𝐞: 𝑳𝒆𝒂𝒓𝒏 𝒊𝒕. 𝑳𝒊𝒗𝒆 𝒊𝒕. 𝑺𝒂𝒗𝒆 𝒂 𝒍𝒊𝒇𝒆. 🩸🚑</h3>
</div>

<br>

Just as a <b>first aider</b> must remain calm, quick, and precise in critical moments, developing this game taught the <b>norME's</b>  team the true value of <b>resilience</b>, <b>teamwork</b>, and <b>careful problem-solving under pressure</b>. This project represents the culmination of our dedication to <b>Object-Oriented Programming</b> and our shared vision of creating an <b>engaging</b>, <b>educational experience</b>. To our instructor,<b> Ms. Fatima Marie Agdon</b>, and to every reader and player who took the time to explore our scenarios: maraming salamat. Thank you for stepping into the shoes of a first responder with us. We hope you enjoyed the journey as much as we enjoyed building it, and we hope it inspires others to act with care and courage—both in the game and in the real world.

<br> 





## ⚠️ 𝑫𝑰𝑺𝑪𝑳𝑨𝑰𝑴𝑬𝑹
<div align="justify">
  This software, including its custom pixel art assets, user interface, and gameplay mechanics, was developed strictly for educational purposes as part of the academic requirements for the Object-Oriented Programming course. Furthermore, all medical scenarios, patient simulations, and close-up injury graphics depicted within the game are entirely fictional and are intended solely for academic demonstration. Unauthorized reproduction or commercial distribution of this project is strictly prohibited.
<b>© 2026 norME's. All rights reserved.</b>
</div>

<br>

<br>


## 𝐑𝐄𝐅𝐄𝐑𝐄𝐍𝐂𝐄
- https://www.redcross.org/take-a-class/resources/learn-first-aid/wounds
- https://www.slideshare.net/slideshow/bls-and-first-aid-pnrc/266119637
- https://www.msdmanuals.com/home/injuries-and-poisoning/first-aid/first-aid-for-cuts-scrapes-and-wounds
- https://caro.doh.gov.ph/wp-content/uploads/2014/09/burns.pdf
