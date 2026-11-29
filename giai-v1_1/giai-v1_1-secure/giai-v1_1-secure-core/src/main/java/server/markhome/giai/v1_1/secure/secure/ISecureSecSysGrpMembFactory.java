
// Description: Java JPA Factory interface for SecSysGrpMemb.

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

package server.markhome.giai.v1_1.secure.secure;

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

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureSecSysGrpMembFactory interface for SecSysGrpMemb
 */
public interface ISecureSecSysGrpMembFactory extends ISecureProtSecSysGrpMembFactory
{

	/**
	 *	Allocate a primary key for SecSysGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpMembPKey newPKey();

	/**
	 *	Allocate a protected key for SecSysGrpMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpMembPKey asProtected(ISecureSecSysGrpMembPKey src);

	/**
	 *	Allocate a primary history key for SecSysGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysGrpMembHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysGrpMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpMembHPKey asProtected(ISecureSecSysGrpMembHPKey src);

	/**
	 *	Allocate a SysGrpIdx key over SecSysGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpMembBySysGrpIdxKey newBySysGrpIdxKey();

	/**
	 *	Allocate a protected SysGrpIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpMembBySysGrpIdxKey asProtected(ISecureSecSysGrpMembBySysGrpIdxKey src);

	/**
	 *	Allocate a LoginIdx key over SecSysGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpMembByLoginIdxKey newByLoginIdxKey();

	/**
	 *	Allocate a protected LoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpMembByLoginIdxKey asProtected(ISecureSecSysGrpMembByLoginIdxKey src);

	/**
	 *	Allocate a SecSysGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpMemb newRec();

	/**
	 *	Allocate a protected SecSysGrpMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpMemb asProtected(ISecureSecSysGrpMemb src);

	/**
	 *	Allocate a SecSysGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpMembH newHRec();

	/**
	 *	Allocate a protected SecSysGrpMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpMembH asProtected(ISecureSecSysGrpMembH src);

}
