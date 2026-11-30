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

public interface SnapshotControl extends Control {
	String SHOOTING_STOPPED = "SHOOTING_STOPPED";
	String STORAGE_ERROR = "STORAGE_ERROR";
	String WAITING_UNFREEZE = "WAITING_UNFREEZE";
	int FREEZE = -2;
	int FREEZE_AND_CONFIRM = -1;

	void setDirectory(String directory);

	String getDirectory();

	void setFilePrefix(String prefix);

	String getFilePrefix();

	void setFileSuffix(String suffix);

	String getFileSuffix();

	void start(int maxShots) throws SecurityException;

	void stop();

	void unfreeze(boolean save);
}
