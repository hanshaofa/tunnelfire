export default {
    stickSize: {
        type: Number, default: 8,
    },
    isActive: {
        type: Boolean,
        required: false,
        default() {
            return false;
        }
    },
    isDraggable: {
        type: Boolean,
        required: false,
        default() {
            return true;
        }
    },
    isResizable: {
        type: Boolean,
        required: false,
        default() {
            return true;
        }
    },
    aspectRatio: {
        type: Boolean,
        required: false,
        default() {
            return false;
        }
    },
    w: {
        type: Number,
        required: false,
        default() {
            return 200;
        }
    },
    h: {
        type: Number,
        required: false,
        default() {
            return 200;
        }
    },
    minw: {
        type: Number,
        required: false,
        default() {
            return 50;
        }
    },
    minh: {
        type: Number,
        required: false,
        default() {
            return 50;
        }
    },
    x: {
        type: Number,
        required: false,
        default() {
            return 0;
        }
    },
    y: {
        type: Number,
        required: false,
        default() {
            return 0;
        }
    },
    z: {
        type: Number,
        required: false,
        default() {
            return 0;
        }
    },
    sticks: {
        type: Array,
        required: false,
        default() {
            return ['tl', 'tm', 'tr', 'mr', 'br', 'bm', 'bl', 'ml'];
        }
    },
    preventActiveBehavior: {
        type: Boolean,
        required: false,
        default() {
            return false;
        }
    },
    parentLimitation: {
        type: Boolean,
        required: false,
        default() {
            return false;
        }
    },
    snapToGrid: {
        type: Boolean,
        required: false,
        default() {
            return false;
        }
    },
    gridX: {
        type: Number,
        required: false,
        default() {
            return 10;
        }
    },
    gridY: {
        type: Number,
        required: false,
        default() {
            return 10;
        }
    },
    parentW: {
        type: Number,
        required: false,
        default() {
            return 0;
        }
    },
    parentH: {
        type: Number,
        required: false,
        default() {
            return 0;
        }
    },
    parentScaleX: {
        type: Number,
        required: false,
        default() {
            return 1;
        }
    },
    parentScaleY: {
        type: Number,
        required: false,
        default() {
            return 1;
        }
    },
    axis: {
        type: String,
        required: false,
        default() {
            return 'both'
        },
        validator(val) {
            return ['x', 'y', 'both', 'none'].indexOf(val) >= 0;
        }
    },
    dragHandle: {
        type: String,
        required: false,
    },
    dragCancel: {
        type: String,
        required: false,
    },
    contentClass: {
        type: String,
        default() {
            return 'svdr'
        }
    }
}