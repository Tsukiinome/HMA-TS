package io.github.tsukiinome.hma_ts.ui.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import dev.androidbroadcast.vbpd.viewBinding
import icu.nullptr.hidemyapplist.common.Utils.conflictedModules
import icu.nullptr.hidemyapplist.service.ServiceClient
import icu.nullptr.hidemyapplist.ui.util.applyPageWindowInsets
import icu.nullptr.hidemyapplist.ui.util.navController
import icu.nullptr.hidemyapplist.ui.util.setupToolbar
import io.github.tsukiinome.hma_ts.R
import io.github.tsukiinome.hma_ts.databinding.FragmentFixIssueBinding
import io.github.tsukiinome.hma_ts.ui.adapter.FixIssueAdapter

class FixIssueFragment : Fragment(R.layout.fragment_fix_issue) {

    private val binding by viewBinding(FragmentFixIssueBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(binding.toolbar) {
            setupToolbar(
                toolbar = this,
                title = getString(R.string.home_migrate_data_fix_button),
            )
            setNavigationIcon(R.drawable.baseline_arrow_back_24)
            setNavigationOnClickListener { navController.popBackStack() }
        }

       with(binding.list) {
           layoutManager = LinearLayoutManager(requireContext())
           adapter = FixIssueAdapter(requireContext(), conflictedModules.filter {
               ServiceClient.getPackageInfo(it, 0) != null
           })
       }

        binding.root.applyPageWindowInsets()
    }

    @Suppress("unused")
    companion object {
        @JvmStatic
        fun newInstance() = FixIssueFragment()
    }
}
