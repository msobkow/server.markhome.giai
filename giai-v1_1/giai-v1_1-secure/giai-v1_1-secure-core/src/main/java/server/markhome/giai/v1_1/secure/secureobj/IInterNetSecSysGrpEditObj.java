// Description: Java 25 Instance Edit Object interface for InterNet SecSysGrp.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secureobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetSecSysGrpEditObj
	extends IInterNetSecSysGrpObj, ISecureSecSysGrpEditObj
{
	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureSecSysGrpObj create();

	/*
	 *	Update the instance.
	 */
	SecureSecSysGrpEditObj update();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get a list ISecureSecSysGrpIncObj instances referenced by the IncByGrp key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecSysGrpIncObj instances referenced by the IncByGrp key.
	 */
	List<ISecureSecSysGrpIncObj> getOptionalComponentsIncByGrp();

	/**
	 *	Get a list ISecureSecSysGrpMembObj instances referenced by the MembByGrp key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecSysGrpMembObj instances referenced by the MembByGrp key.
	 */
	List<ISecureSecSysGrpMembObj> getOptionalChildrenMembByGrp();

	/**
	 *	Get a list ISecureSecClusGrpObj instances referenced by the ImplClusGrp key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecClusGrpObj instances referenced by the ImplClusGrp key.
	 */
	List<ISecureSecClusGrpObj> getOptionalComponentsImplClusGrp();

	/**
	 *	Get a list ISecureSecTentGrpObj instances referenced by the ImplTentGrp key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecTentGrpObj instances referenced by the ImplTentGrp key.
	 */
	List<ISecureSecTentGrpObj> getOptionalComponentsImplTentGrp();

	/**
	 *	Get the ISecureSecSysRoleObj instance referenced by the ImplSysRole key.
	 *
	 *	@return	The ISecureSecSysRoleObj instance referenced by the ImplSysRole key.
	 */
	ISecureSecSysRoleObj getOptionalComponentsImplSysRole();

	/**
	 *	Get the optional ISecureSecSysRoleObj instance referenced by the ImplSysRole key.
	 *
	 *	@return	The optional ISecureSecSysRoleObj instance referenced by the ImplSysRole key.
	 */
	ISecureSecSysRoleObj getOptionalComponentsImplSysRole( boolean forceRead );

	/**
	 *	Get a list ISecureSecClusRoleObj instances referenced by the ImplClusRole key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecClusRoleObj instances referenced by the ImplClusRole key.
	 */
	List<ISecureSecClusRoleObj> getOptionalComponentsImplClusRole();

	/**
	 *	Get a list ISecureSecTentRoleObj instances referenced by the ImplTentRole key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecTentRoleObj instances referenced by the ImplTentRole key.
	 */
	List<ISecureSecTentRoleObj> getOptionalComponentsImplTentRole();

	/**
	 *	Get a list ISecureSecSysGrpIncObj instances referenced by the SysGrpByName key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecSysGrpIncObj instances referenced by the SysGrpByName key.
	 */
	List<ISecureSecSysGrpIncObj> getOptionalChildrenSysGrpByName();

	/**
	 *	Get a list ISecureSecSysRoleEnablesObj instances referenced by the RoleByEnableName key.
	 *
	 *	@return	The (potentially empty) list of ISecureSecSysRoleEnablesObj instances referenced by the RoleByEnableName key.
	 */
	List<ISecureSecSysRoleEnablesObj> getOptionalChildrenRoleByEnableName();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
