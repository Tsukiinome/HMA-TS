#!/system/bin/sh

# ref: https://github.com/PerformanC/ReZygisk/blob/main/module/src/rezygisk.sh

set -e

# INFO: This script gets moved to /data/adb/boot-completed.d/hmats.sh

# INFO: This script is utilized so that when HMA-TS is disabled, it still can clean up its
#         module.prop, making it not have traces of its old status.

MODDIR=/data/adb/modules/hma_ts_zygisk
ACTION="$MODDIR/action.sh"
ACTION_BAK="$MODDIR/action.sh.bak"
DISABLE="$MODDIR/disable"

# INFO: Resets HMA-TS's module.prop to its default state which is saved upon installation.
cp "$MODDIR/module.prop.bak" "$MODDIR/module.prop"

if [ -f "$DISABLE" ]; then
    if [ -f "$ACTION" ] && [ ! -f "$ACTION_BAK" ]; then
        mv "$ACTION" "$ACTION_BAK"
    fi
else
    if [ -f "$ACTION_BAK" ] && [ ! -f "$ACTION" ]; then
        mv "$ACTION_BAK" "$ACTION"
    fi

    (
        sleep 5

        # INFO: The service writes status.json as soon as it starts (workMode 3, loading) and
        #         rewrites it once the hooks are installed. Wait until it leaves the loading
        #         state, otherwise the description would stay on "Loading" until the Action
        #         button is pressed.
        try=1
        while [ "$try" -le 120 ]; do
            STATUS_FILE=$(printf '%s' /data/misc/hide_my_applist_*/status.json)
            if [ -n "$STATUS_FILE" ] && [ -s "$STATUS_FILE" ]; then
                MODE=$(grep -o '"workMode":[0-9]*' "$STATUS_FILE" | cut -f2 -d: || true)
                [ -n "$MODE" ] && [ "$MODE" != "0" ] && [ "$MODE" != "3" ] && break
            fi
            sleep 1
            try=$((try + 1))
        done

        sh "$MODDIR/update_desc.sh"
    ) &
fi

true
