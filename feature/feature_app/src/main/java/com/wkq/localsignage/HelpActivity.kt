package com.wkq.localsignage

import android.content.res.Configuration
import com.wkq.google.GoogleKit
import com.wkq.localsignage.feature.app.databinding.ActivityHelpBinding

class HelpActivity : SignageActivity<ActivityHelpBinding>() {
    override fun initView() {
        GoogleKit.firebase.logEvent("help_screen_opened")
        binding.helpGroups.adaptTwoColumns()
        binding.toolbar.wrapTitle()
        enableEdgeToEdgeSystemBars()
        binding.toolbarContainer.applySystemBarPadding(top = true, horizontal = true)
        binding.helpScroll.applySystemBarPadding(bottom = true, horizontal = true)
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.quickStartButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_QUICK_START) }
        binding.contentButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_CONTENT) }
        binding.htmlButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_HTML) }
        binding.playbackButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_PLAYBACK) }
        binding.multiDeviceButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_MULTI_DEVICE) }
        binding.autostartButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_AUTOSTART) }
        binding.troubleshootingButton.setOnClickListener {
            openArticle(HelpArticleActivity.ARTICLE_TROUBLESHOOTING)
        }
        binding.purchaseButton.setOnClickListener { openArticle(HelpArticleActivity.ARTICLE_PURCHASE) }
        binding.enterpriseSupportButton.setOnClickListener {
            openArticle(HelpArticleActivity.ARTICLE_ENTERPRISE_DEPLOYMENT)
        }
        binding.legalButton.setOnClickListener {
            startActivity(android.content.Intent(this, LegalCenterActivity::class.java))
        }
        if (resources.configuration.uiMode and Configuration.UI_MODE_TYPE_MASK ==
            Configuration.UI_MODE_TYPE_TELEVISION
        ) {
            binding.quickStartButton.post { binding.quickStartButton.requestFocus() }
        }
    }

    override fun initData() = Unit

    private fun openArticle(article: String) {
        startActivity(HelpArticleActivity.intent(this, article))
    }
}
