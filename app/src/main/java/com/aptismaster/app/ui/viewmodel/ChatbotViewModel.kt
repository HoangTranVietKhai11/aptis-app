package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aptismaster.app.data.model.ChatbotFlow
import com.aptismaster.app.data.model.MessageNode
import com.aptismaster.app.data.repository.MainRepository
import com.aptismaster.app.utils.JsonUtils
import com.google.gson.reflect.TypeToken
import com.aptismaster.app.AptisApplication

class ChatbotViewModel(private val repository: MainRepository) : ViewModel() {
    
    private val _messages = MutableLiveData<List<Pair<String, Boolean>>>() // (text, isUser)
    val messages: LiveData<List<Pair<String, Boolean>>> = _messages

    private val _currentOptions = MutableLiveData<List<com.aptismaster.app.data.model.UserOption>>()
    val currentOptions: LiveData<List<com.aptismaster.app.data.model.UserOption>> = _currentOptions

    private var currentFlow: ChatbotFlow? = null
    private var currentNode: MessageNode? = null

    init {
        loadChatbotData()
    }

    private fun loadChatbotData() {
        val typeToken = object : TypeToken<List<ChatbotFlow>>() {}
        val flows = JsonUtils.loadListFromAsset(AptisApplication.instance, "chatbot.json", typeToken)
        if (flows.isNotEmpty()) {
            currentFlow = flows[0]
            currentNode = currentFlow?.messageNodes?.find { it.nodeId == "start" }
            _messages.value = listOf(Pair(currentNode?.message ?: "", false))
            _currentOptions.value = currentNode?.userOptions ?: emptyList()
        }
    }

    fun onUserOptionSelected(option: com.aptismaster.app.data.model.UserOption) {
        val currentList = _messages.value?.toMutableList() ?: mutableListOf()
        currentList.add(Pair(option.text, true))
        _messages.value = currentList

        val nextNodeId = option.nextNodeId
        if (nextNodeId != null) {
            currentNode = currentFlow?.messageNodes?.find { it.nodeId == nextNodeId }
            currentNode?.let {
                currentList.add(Pair(it.message, false))
                _messages.value = currentList
                _currentOptions.value = it.userOptions
            }
        } else {
            // End of conversation
            currentList.add(Pair("Great job! Conversation finished.", false))
            _messages.value = currentList
            _currentOptions.value = emptyList()
        }
    }
}
