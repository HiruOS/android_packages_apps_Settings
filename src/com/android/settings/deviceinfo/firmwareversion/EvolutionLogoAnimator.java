/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.deviceinfo.firmwareversion;

import android.view.View;
import android.widget.TextView;

import com.android.settings.R;

public final class EvolutionLogoAnimator {
    private EvolutionLogoAnimator() {}

    public static void bind(View root) {
        final GlowView  holo = root.findViewById(R.id.evolution_rgb_glow);
        final TextView logo = root.findViewById(R.id.evolution_logo_main);

        if (holo == null) return;

        // HiruOS: GlowView desenha o wordmark Evolution X, entao fica oculta;
        // o TextView "HiruOS" do layout e o logo visivel.
        if (logo != null) {
            logo.setVisibility(View.VISIBLE);
        }
        holo.setVisibility(View.GONE);
    }
}
