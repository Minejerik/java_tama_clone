package dev.minejerik.tama;

import dev.minejerik.tama.displays.BotDisplay;
import dev.minejerik.tama.enums.ActionPressed;
import net.dv8tion.jda.api.*;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.components.ActionRow;
import net.dv8tion.jda.api.interactions.components.buttons.Button;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;

import java.awt.*;
import java.util.EnumSet;
import java.util.HashMap;

public class Bot extends ListenerAdapter {

    public HashMap<User, BotDisplay> games = new HashMap<User, BotDisplay>();

    public static void main(String[] args) {
        EnumSet<GatewayIntent> intents = EnumSet.noneOf(GatewayIntent.class);
        JDA jda = JDABuilder.createLight(TOKEN.BOT_TOKEN).addEventListeners(new Bot()).setStatus(OnlineStatus.IDLE).setActivity(Activity.of(Activity.ActivityType.CUSTOM_STATUS, "/play for tamabotchi!")).build();

        CommandListUpdateAction commands = jda.updateCommands();

        commands.addCommands(Commands.slash("play", "Start/Continue the tama game!"));

        commands.addCommands(Commands.slash("mute", "Your Tamabotchi won't DM you anymore!"));

        commands.addCommands(Commands.slash("stop", "Stop, and delete, your game!"));

        commands.addCommands(Commands.slash("about", "About tamabotchi!"));

        commands.addCommands(Commands.slash("help", "Help with tamabotchi's commands!"));

        commands.queue();
    }

    public BotDisplay getOrMakeUserGame(User user) {
        if (games.containsKey(user)) {
            return games.get(user);
        } else {
            Game game = new Game();
            BotDisplay botDisplay = new BotDisplay(game, user);
            games.put(user, botDisplay);
            return botDisplay;
        }
    }

    public BotDisplay getUserGame(User user) {
        return games.getOrDefault(user, null);
    }

    public MessageEmbed getGameEmbed(BotDisplay display, String userName) {
        EmbedBuilder eb = new EmbedBuilder();
        eb.setTitle(String.format("%s's Tamabotchi!!", userName));
        eb.setColor(new Color(225, 183, 112));

        eb.setDescription("```" + display.printGame(display.game.getGameState()) + "```");

        return eb.build();
    }

    public void play(SlashCommandInteractionEvent event) {
        String userID = event.getUser().getId();

        BotDisplay display = getOrMakeUserGame(event.getUser());

        MessageEmbed embed = getGameEmbed(display, event.getUser().getName());

        event.replyEmbeds(embed).addComponents(
                ActionRow.of(
                        Button.primary(userID + ":A", "A"),
                        Button.primary(userID + ":B", "B"),
                        Button.primary(userID + ":C", "C")
                )
        ).queue();
    }

    public void mute(SlashCommandInteractionEvent event) {
        BotDisplay display = getUserGame(event.getUser());
        EmbedBuilder eb = new EmbedBuilder();
        eb.setColor(new Color(225, 183, 112));
        if (display != null) {
            display.muted = !display.muted;
            eb.setTitle(String.format("Your game is now %s!", display.muted ? "muted" : "unmuted"));
            eb.setFooter(String.format("Your game %s message you now", display.muted ? "will not" : "will"));
            event.replyEmbeds(eb.build()).queue();
        } else {
            eb.setTitle("You don't have a game running!");
            eb.setFooter("/play to start one :3");
            event.replyEmbeds(eb.build()).queue();
        }
    }

    public void stopPlaying(SlashCommandInteractionEvent event) {
        EmbedBuilder eb = new EmbedBuilder();
        eb.setColor(new Color(225, 183, 112));
        if (getUserGame(event.getUser()) != null) {
            String userID = event.getUser().getId();
            eb.setTitle("Are you sure you want to stop **AND DELETE** your game?");
            eb.setDescription("Your game can not be recovered after this");
            event.replyEmbeds(eb.build()).addComponents(
                    ActionRow.of(
                            Button.primary(userID + ":CANCEL", "Keep my game"),
                            Button.danger(userID + ":DELETE", "Delete my game")
                    )
            ).queue();
        } else {
            eb.setTitle("You don't have a game running!");
            eb.setFooter("/play to start one :3");
            event.replyEmbeds(eb.build()).queue();
        }
    }

    public void about(SlashCommandInteractionEvent event) {
        EmbedBuilder eb = new EmbedBuilder();
        eb.setColor(new Color(225, 183, 112));
        eb.setTitle("Tamabotchi About!!");
        eb.setDescription("**Currently does not save if bot is restarted!!**");
        eb.addField("Programmer", "This bot was programmed by [Minejerik](https://minejerik.dev)", false);
        eb.addField("Artist", "Art (pfp/banner) by Glermy!", false);
        event.replyEmbeds(eb.build()).queue();
    }

    public void help(SlashCommandInteractionEvent event) {
        EmbedBuilder eb = new EmbedBuilder();
        eb.setColor(new Color(225, 183, 112));
        eb.setTitle("Tamabotchi help");
        eb.setDescription("How to use the Tamabotchi bot!!");
        eb.addField("`/play`", "Starts, or continues, a game!!", false);
        eb.addField("`/mute`", "Start/Stops your tamabotchi from dming you", false);
        eb.addField("`/stop`", "Stops & deletes the current game", false);
        eb.addField("`/about`", "Brings up the about for this bot", false);
        eb.addField("`/help`", "Brings up this menu", false);
        event.replyEmbeds(eb.build()).queue();
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        switch (event.getName()) {
            case "play":
                play(event);
                break;
            case "mute":
                mute(event);
                break;
            case "stop":
                stopPlaying(event);
                break;
            case "about":
                about(event);
                break;
            case "help":
                help(event);
                break;

        }
    }

    @Override
    public void onButtonInteraction(ButtonInteractionEvent event) {
        String[] id = event.getComponentId().split(":");
        String authorID = id[0];
        String type = id[1];

        if (!authorID.equals(event.getUser().getId())) {
            return;
        }

        event.deferEdit().queue();
        if (type.equals("A") || type.equals("B") || type.equals("C")) {

            ActionPressed actionPressed = ActionPressed.C;
            actionPressed = switch (type) {
                case "A" -> ActionPressed.A;
                case "B" -> ActionPressed.B;
                case "C" -> ActionPressed.C;
                default -> actionPressed;
            };

            BotDisplay botDisplay = getOrMakeUserGame(event.getUser());
            botDisplay.game.updateGameState(actionPressed);

            MessageEmbed embed = getGameEmbed(botDisplay, event.getUser().getName());

            event.getHook().editOriginalEmbeds(embed).queue();
        } else if (type.equals("CANCEL") || type.equals("DELETE")) {
            EmbedBuilder eb = new EmbedBuilder();
            eb.setColor(new Color(225, 183, 112));
            switch (type) {
                case "CANCEL":
                    eb.setTitle("Canceled Deletion");
                    event.getHook().editOriginalComponents().queue();
                    event.getHook().editOriginalEmbeds(eb.build()).queue();
                    break;
                case "DELETE":
                    eb.setTitle("Your game has been deleted");
                    eb.setDescription("thank you for playing");
                    eb.setFooter("/play to start another");
                    event.getHook().editOriginalComponents().queue();
                    event.getHook().editOriginalEmbeds(eb.build()).queue();
                    getUserGame(event.getUser()).close();
                    games.remove(event.getUser());
                    break;
            }

        }

    }
}
