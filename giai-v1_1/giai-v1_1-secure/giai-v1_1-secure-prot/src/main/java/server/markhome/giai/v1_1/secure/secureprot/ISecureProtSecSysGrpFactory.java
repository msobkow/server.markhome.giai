
// Description: Java Protected Factory interface for SecSysGrp.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.secure.secureprot;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureProtSecSysGrpFactory protected interface for SecSysGrp
 */
public interface ISecureProtSecSysGrpFactory extends ISecurePubSecSysGrpFactory
{

	/**
	 *	Allocate a protected primary history key for SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecSysGrp instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSysGrpHPKey asPublic(ISecureProtSecSysGrpHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpByUNameIdxKey asPublic(ISecureProtSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a protected SecLevelIdx key over protected SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpBySecLevelIdxKey newProtBySecLevelIdxKey();

	/**
	 *	Allocate a public SecLevelIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpBySecLevelIdxKey asPublic(ISecureProtSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a protected SecSysGrp interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrp newProtRec();

	/**
	 *	Allocate a public SecSysGrp interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrp asPublic(ISecureProtSecSysGrp src);

	/**
	 *	Allocate a protected SecSysGrp history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpH newProtHRec();

	/**
	 *	Allocate a public SecSysGrp history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpH asPublic(ISecureProtSecSysGrpH src);

}
