// Description: Java 25 JavaFX Display Element Factory Interface for SecSysRoleEnables.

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

package server.markhome.giai.v1_1.secure.securejavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/**
 *	ISecureJavaFXSecSysRoleEnablesFactory JavaFX Display Element Factory Interface
 *	for SecSysRoleEnables.
 */
public interface ISecureJavaFXSecSysRoleEnablesFactory
{
	public CFGridPane newAttrPane( ICFFormManager formManager, ISecureSecSysRoleEnablesObj javaFXFocus );

	public CFBorderPane newListPane( ICFFormManager formManager,
		ISecureSecSysRoleObj argContainer,
		ISecureSecSysRoleEnablesObj argFocus,
		Collection<ISecureSecSysRoleEnablesObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain );

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		ISecureSecSysRoleEnablesObj argFocus,
		ISecureSecSysRoleObj argContainer,
		Collection<ISecureSecSysRoleEnablesObj> argDataCollection,
		ISecureJavaFXSecSysRoleEnablesChosen whenChosen );

	public CFTabPane newEltTabPane( ICFFormManager formManger, ISecureSecSysRoleEnablesObj javaFXFocus );

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, ISecureSecSysRoleEnablesObj javaFXFocus, ICFDeleteCallback callback );

	public CFSplitPane newAddPane( ICFFormManager formManger, ISecureSecSysRoleEnablesObj javaFXFocus );

	public CFSplitPane newViewEditPane( ICFFormManager formManger, ISecureSecSysRoleEnablesObj javaFXFocus );

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		ISecureSecSysRoleEnablesObj javaFXFocus,
		ISecureSecSysRoleObj argContainer,
		Collection<ISecureSecSysRoleEnablesObj> argDataCollection,
		ISecureJavaFXSecSysRoleEnablesChosen whenChosen );

	public CFBorderPane newAddForm( ICFFormManager formManager, ISecureSecSysRoleEnablesObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean allowSave );

	public CFBorderPane newViewEditForm( ICFFormManager formManager, ISecureSecSysRoleEnablesObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd );
}
