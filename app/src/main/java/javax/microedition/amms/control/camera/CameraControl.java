/*
 * Copyright 2020 Nikita Shakarun
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;
import javax.microedition.media.MediaException;

public interface CameraControl extends Control {
	int ROTATE_LEFT = 2;
	int ROTATE_RIGHT = 3;
	int ROTATE_NONE = 1;
	int UNKNOWN = -1004;

	int getCameraRotation();

	void enableShutterFeedback(boolean enable) throws MediaException;

	boolean isShutterFeedbackEnabled();

	String[] getSupportedExposureModes();

	void setExposureMode(String mode);

	String getExposureMode();

	int[] getSupportedVideoResolutions();

	int[] getSupportedStillResolutions();

	void setVideoResolution(int index);

	void setStillResolution(int index);

	int getVideoResolution();

	int getStillResolution();
}
