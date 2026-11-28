// Description: Java 25 Private Security Control Interface.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.secure;

import java.util.List;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFDbKeyHash256;
import server.markhome.giai.v1_1.secure.securepub.ISecurePubSecurityService;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtSecurityService;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtSecurityControl;

/*
 *	An ISecureSecurityControl is the private security service control interface
 *	used by the system to tell registered caches what information to forget about, including
 *	users, permission groups, tenants, clusters, or the entire cache of information. Application logic
 *	should never invoke the control interface for any reason.  It is intended solely for use by the
 *	infrastructure to issue commands to security cache implementations that have registered for change
 *	and control propagation.
 */
public interface ISecureSecurityControl extends ISecureProtSecurityControl, ISecureSecurityService {
}
