/**
 * AJSD Chatbot front-end logic.
 *
 * Sends the user's input to the POST /chat REST endpoint asynchronously with
 * fetch, then re-binds the updated conversation returned by the server to the
 * "Our conversation" panel without refreshing the page.
 */
(function () {
    'use strict';

    const conversationPanel = document.getElementById('conversation');
    const inputField = document.getElementById('userInput');
    const askButton = document.getElementById('askButton');

    /**
     * Creates the DOM for a single message.
     * New lines ("\n") in the message text are replaced with <br> elements.
     */
    function createMessageElement(sender, text) {
        const wrapper = document.createElement('div');
        wrapper.className = 'message ' +
            (sender === 'chatbot' ? 'message-chatbot' : 'message-user');

        const senderLabel = document.createElement('span');
        senderLabel.className = 'message-sender';
        senderLabel.textContent = sender === 'chatbot' ? 'Chatbot says' : 'You requested';

        const textElement = document.createElement('p');
        textElement.className = 'message-text';

        // Replace "\n" with visible new lines
        const lines = String(text == null ? '' : text).split('\n');
        lines.forEach(function (line, index) {
            textElement.appendChild(document.createTextNode(line));
            if (index < lines.length - 1) {
                textElement.appendChild(document.createElement('br'));
            }
        });

        wrapper.appendChild(senderLabel);
        wrapper.appendChild(textElement);
        return wrapper;
    }

    /** Scrolls the conversation panel down to the latest message. */
    function scrollToBottom() {
        conversationPanel.scrollTop = conversationPanel.scrollHeight;
    }

    /**
     * Re-renders the whole conversation from the server's response.
     * Each entry is expected to look like { sender: 'chatbot'|'user', text: '...' }.
     */
    function renderConversation(conversation) {
        conversationPanel.innerHTML = '';
        (conversation || []).forEach(function (message) {
            conversationPanel.appendChild(
                createMessageElement(message.sender, message.text));
        });
        scrollToBottom();
    }

    /** Sends the user's message to POST /chat and updates the panel. */
    function sendMessage() {
        const message = inputField.value.trim();
        if (!message) {
            return;
        }

        askButton.disabled = true;

        fetch('/chat', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message: message })
        })
            .then(function (response) {
                if (!response.ok) {
                    throw new Error('Server returned ' + response.status);
                }
                return response.json();
            })
            .then(function (data) {
                if (Array.isArray(data.conversation)) {
                    // Server returned the updated conversation context
                    renderConversation(data.conversation);
                } else {
                    // Fallback: build the new entries from the returned messages
                    conversationPanel.appendChild(
                        createMessageElement('user', data.userMessage != null ? data.userMessage : message));
                    conversationPanel.appendChild(
                        createMessageElement('chatbot', data.response));
                    scrollToBottom();
                }

                // Clear the input field after submission
                inputField.value = '';
            })
            .catch(function (error) {
                conversationPanel.appendChild(
                    createMessageElement('chatbot',
                        'Sorry, something went wrong while contacting the chatbot.\n' + error));
                scrollToBottom();
            })
            .finally(function () {
                askButton.disabled = false;
                inputField.focus();
            });
    }

    askButton.addEventListener('click', sendMessage);

    // Also allow submitting with the Enter key
    inputField.addEventListener('keydown', function (event) {
        if (event.key === 'Enter') {
            event.preventDefault();
            sendMessage();
        }
    });
})();
