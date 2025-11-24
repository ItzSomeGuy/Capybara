package com.chipset.commands;

import com.jagrosh.jdautilities.command.SlashCommand;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import com.jagrosh.jdautilities.command.SlashCommandEvent;
import net.dv8tion.jda.api.interactions.components.ActionRow;
import net.dv8tion.jda.api.interactions.components.selections.EntitySelectMenu;
import net.dv8tion.jda.api.interactions.components.text.TextInput;
import net.dv8tion.jda.api.interactions.components.text.TextInputStyle;
import net.dv8tion.jda.api.interactions.modals.Modal;

/**
 * IDEAS
 *
 * manage LFG events
 * manage LFG channels
 * manage LFG permissions
 *
 */

public class LFG extends SlashCommand {
    public LFG() {
        this.name = "lfg";
        this.help = "looking for games";

        this.children = new SlashCommand[]{
                new SubLFGCreate(),
                new SubLFGDelete()
        };
    }

    @Override
    protected void execute(SlashCommandEvent event) {}

    private static class SubLFGCreate extends SlashCommand {
        public SubLFGCreate() {
            this.name = "create";
            this.help = "create a new LFG to play some games with your friend";
        }

        @Override
        protected void execute(SlashCommandEvent event) {
            /*
             * create modal
             * use data from modal to create LFG post
             * add parent to post
             */

            TextInput game = TextInput.create("game", "Game", TextInputStyle.SHORT)
                    .setPlaceholder("name of the game")
                    .setRequiredRange(1, 30)
                    .build();
            TextInput desc = TextInput.create("desc", "Description", TextInputStyle.PARAGRAPH)
                    .setPlaceholder("no one is going to want to play it, but you might as well try to sell them on it")
                    .setRequiredRange(1, 2000)
                    .build();
            Modal modal = Modal.create("lfg_create", "New LFG")
                    .addComponents(ActionRow.of(game), ActionRow.of(desc))
                    .build();
            event.replyModal(modal).queue();
        }
    }
    private static class SubLFGDelete extends SlashCommand {
        public SubLFGDelete() {
            this.name = "remove";
            this.help = "removes an existing LFG";
        }

        @Override
        protected void execute(SlashCommandEvent event) {
            EntitySelectMenu menu = EntitySelectMenu.create("lfg_remove", EntitySelectMenu.SelectTarget.CHANNEL)
                    .setPlaceholder("who gets the chopping block tonight?")
                    .setChannelTypes(ChannelType.GUILD_PUBLIC_THREAD)
                    .setRequiredRange(1, 1)
                    .build();

            event.reply("What LFG would you like to remove?")
                    .addActionRow(menu)
                    .setEphemeral(true)
                    .queue();
        }
    }
}