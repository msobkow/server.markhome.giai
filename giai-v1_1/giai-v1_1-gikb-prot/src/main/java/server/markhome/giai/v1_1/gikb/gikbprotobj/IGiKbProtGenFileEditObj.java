// Description: Java 25 Protected Instance Edit Object interface for GiKb GenFile.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtGenFileEditObj
	extends IGiKbProtGenFileObj, IGiKbProtGenRuleEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtGenFileObj.
	 */
	IGiKbProtGenFileObj getOrigAsGenFile();

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the SrcBundleGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the SrcBundleGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsSrcBundleGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the SrcBundleGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the SrcBundleGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsSrcBundleGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the BasePackageGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the BasePackageGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsBasePackageGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the BasePackageGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the BasePackageGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsBasePackageGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the ModuleNameGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the ModuleNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsModuleNameGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the ModuleNameGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the ModuleNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsModuleNameGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the SubPackageGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the SubPackageGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsSubPackageGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the SubPackageGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the SubPackageGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsSubPackageGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the ExpClassGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the ExpClassGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpClassGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the ExpClassGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the ExpClassGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpClassGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpKeyNameGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpKeyNameGel( boolean forceRead );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the ExpFileNameGel key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the ExpFileNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpFileNameGel();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the ExpFileNameGel key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the ExpFileNameGel key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsExpFileNameGel( boolean forceRead );

	/**
	 *	Get the optional String attribute GenerateOnce.
	 *
	 *	@return	The optional String attribute GenerateOnce.
	 */
	String getOptionalGenerateOnce();

	/**
	 *	Set the optional String attribute GenerateOnce.
	 *
	 *	@param value The optional String attribute GenerateOnce value to be applied.
	 */
	void setOptionalGenerateOnce(String value);

	/**
	 *	Get the optional String attribute SourceBundle.
	 *
	 *	@return	The optional String attribute SourceBundle.
	 */
	String getOptionalSourceBundle();

	/**
	 *	Set the optional String attribute SourceBundle.
	 *
	 *	@param value The optional String attribute SourceBundle value to be applied.
	 */
	void setOptionalSourceBundle(String value);

	/**
	 *	Get the optional Long attribute SourceBundleTenantId.
	 *
	 *	@return	The optional Long attribute SourceBundleTenantId.
	 */
	Long getOptionalSourceBundleTenantId();

	/**
	 *	Set the optional Long attribute SourceBundleTenantId.
	 *
	 *	@param value The optional Long attribute SourceBundleTenantId value to be applied.
	 */
	void setOptionalSourceBundleTenantId(Long value);

	/**
	 *	Get the optional Long attribute SourceBundleGelCacheId.
	 *
	 *	@return	The optional Long attribute SourceBundleGelCacheId.
	 */
	Long getOptionalSourceBundleGelCacheId();

	/**
	 *	Set the optional Long attribute SourceBundleGelCacheId.
	 *
	 *	@param value The optional Long attribute SourceBundleGelCacheId value to be applied.
	 */
	void setOptionalSourceBundleGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute SourceBundleGelId.
	 *
	 *	@return	The optional Long attribute SourceBundleGelId.
	 */
	Long getOptionalSourceBundleGelId();

	/**
	 *	Set the optional Long attribute SourceBundleGelId.
	 *
	 *	@param value The optional Long attribute SourceBundleGelId value to be applied.
	 */
	void setOptionalSourceBundleGelId(Long value);

	/**
	 *	Get the optional String attribute ModuleName.
	 *
	 *	@return	The optional String attribute ModuleName.
	 */
	String getOptionalModuleName();

	/**
	 *	Set the optional String attribute ModuleName.
	 *
	 *	@param value The optional String attribute ModuleName value to be applied.
	 */
	void setOptionalModuleName(String value);

	/**
	 *	Get the optional Long attribute ModuleNameTenantId.
	 *
	 *	@return	The optional Long attribute ModuleNameTenantId.
	 */
	Long getOptionalModuleNameTenantId();

	/**
	 *	Set the optional Long attribute ModuleNameTenantId.
	 *
	 *	@param value The optional Long attribute ModuleNameTenantId value to be applied.
	 */
	void setOptionalModuleNameTenantId(Long value);

	/**
	 *	Get the optional Long attribute ModuleNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ModuleNameGelCacheId.
	 */
	Long getOptionalModuleNameGelCacheId();

	/**
	 *	Set the optional Long attribute ModuleNameGelCacheId.
	 *
	 *	@param value The optional Long attribute ModuleNameGelCacheId value to be applied.
	 */
	void setOptionalModuleNameGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute ModuleNameGelId.
	 *
	 *	@return	The optional Long attribute ModuleNameGelId.
	 */
	Long getOptionalModuleNameGelId();

	/**
	 *	Set the optional Long attribute ModuleNameGelId.
	 *
	 *	@param value The optional Long attribute ModuleNameGelId value to be applied.
	 */
	void setOptionalModuleNameGelId(Long value);

	/**
	 *	Get the optional String attribute BasePackageName.
	 *
	 *	@return	The optional String attribute BasePackageName.
	 */
	String getOptionalBasePackageName();

	/**
	 *	Set the optional String attribute BasePackageName.
	 *
	 *	@param value The optional String attribute BasePackageName value to be applied.
	 */
	void setOptionalBasePackageName(String value);

	/**
	 *	Get the optional Long attribute BasePackageTenantId.
	 *
	 *	@return	The optional Long attribute BasePackageTenantId.
	 */
	Long getOptionalBasePackageTenantId();

	/**
	 *	Set the optional Long attribute BasePackageTenantId.
	 *
	 *	@param value The optional Long attribute BasePackageTenantId value to be applied.
	 */
	void setOptionalBasePackageTenantId(Long value);

	/**
	 *	Get the optional Long attribute BasePackageGelCacheId.
	 *
	 *	@return	The optional Long attribute BasePackageGelCacheId.
	 */
	Long getOptionalBasePackageGelCacheId();

	/**
	 *	Set the optional Long attribute BasePackageGelCacheId.
	 *
	 *	@param value The optional Long attribute BasePackageGelCacheId value to be applied.
	 */
	void setOptionalBasePackageGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute BasePackageGelId.
	 *
	 *	@return	The optional Long attribute BasePackageGelId.
	 */
	Long getOptionalBasePackageGelId();

	/**
	 *	Set the optional Long attribute BasePackageGelId.
	 *
	 *	@param value The optional Long attribute BasePackageGelId value to be applied.
	 */
	void setOptionalBasePackageGelId(Long value);

	/**
	 *	Get the optional String attribute SubPackageName.
	 *
	 *	@return	The optional String attribute SubPackageName.
	 */
	String getOptionalSubPackageName();

	/**
	 *	Set the optional String attribute SubPackageName.
	 *
	 *	@param value The optional String attribute SubPackageName value to be applied.
	 */
	void setOptionalSubPackageName(String value);

	/**
	 *	Get the optional Long attribute SubPackageTenantId.
	 *
	 *	@return	The optional Long attribute SubPackageTenantId.
	 */
	Long getOptionalSubPackageTenantId();

	/**
	 *	Set the optional Long attribute SubPackageTenantId.
	 *
	 *	@param value The optional Long attribute SubPackageTenantId value to be applied.
	 */
	void setOptionalSubPackageTenantId(Long value);

	/**
	 *	Get the optional Long attribute SubPackageGelCacheId.
	 *
	 *	@return	The optional Long attribute SubPackageGelCacheId.
	 */
	Long getOptionalSubPackageGelCacheId();

	/**
	 *	Set the optional Long attribute SubPackageGelCacheId.
	 *
	 *	@param value The optional Long attribute SubPackageGelCacheId value to be applied.
	 */
	void setOptionalSubPackageGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute SubPackageGelId.
	 *
	 *	@return	The optional Long attribute SubPackageGelId.
	 */
	Long getOptionalSubPackageGelId();

	/**
	 *	Set the optional Long attribute SubPackageGelId.
	 *
	 *	@param value The optional Long attribute SubPackageGelId value to be applied.
	 */
	void setOptionalSubPackageGelId(Long value);

	/**
	 *	Get the optional String attribute ExpansionClassName.
	 *
	 *	@return	The optional String attribute ExpansionClassName.
	 */
	String getOptionalExpansionClassName();

	/**
	 *	Set the optional String attribute ExpansionClassName.
	 *
	 *	@param value The optional String attribute ExpansionClassName value to be applied.
	 */
	void setOptionalExpansionClassName(String value);

	/**
	 *	Get the optional Long attribute ExpansionClassNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameTenantId.
	 */
	Long getOptionalExpansionClassNameTenantId();

	/**
	 *	Set the optional Long attribute ExpansionClassNameTenantId.
	 *
	 *	@param value The optional Long attribute ExpansionClassNameTenantId value to be applied.
	 */
	void setOptionalExpansionClassNameTenantId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionClassNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameGelCacheId.
	 */
	Long getOptionalExpansionClassNameGelCacheId();

	/**
	 *	Set the optional Long attribute ExpansionClassNameGelCacheId.
	 *
	 *	@param value The optional Long attribute ExpansionClassNameGelCacheId value to be applied.
	 */
	void setOptionalExpansionClassNameGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionClassNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameGelId.
	 */
	Long getOptionalExpansionClassNameGelId();

	/**
	 *	Set the optional Long attribute ExpansionClassNameGelId.
	 *
	 *	@param value The optional Long attribute ExpansionClassNameGelId value to be applied.
	 */
	void setOptionalExpansionClassNameGelId(Long value);

	/**
	 *	Get the optional String attribute ExpansionKeyName.
	 *
	 *	@return	The optional String attribute ExpansionKeyName.
	 */
	String getOptionalExpansionKeyName();

	/**
	 *	Set the optional String attribute ExpansionKeyName.
	 *
	 *	@param value The optional String attribute ExpansionKeyName value to be applied.
	 */
	void setOptionalExpansionKeyName(String value);

	/**
	 *	Get the optional Long attribute ExpansionKeyNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameTenantId.
	 */
	Long getOptionalExpansionKeyNameTenantId();

	/**
	 *	Set the optional Long attribute ExpansionKeyNameTenantId.
	 *
	 *	@param value The optional Long attribute ExpansionKeyNameTenantId value to be applied.
	 */
	void setOptionalExpansionKeyNameTenantId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionKeyNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameGelCacheId.
	 */
	Long getOptionalExpansionKeyNameGelCacheId();

	/**
	 *	Set the optional Long attribute ExpansionKeyNameGelCacheId.
	 *
	 *	@param value The optional Long attribute ExpansionKeyNameGelCacheId value to be applied.
	 */
	void setOptionalExpansionKeyNameGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionKeyNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameGelId.
	 */
	Long getOptionalExpansionKeyNameGelId();

	/**
	 *	Set the optional Long attribute ExpansionKeyNameGelId.
	 *
	 *	@param value The optional Long attribute ExpansionKeyNameGelId value to be applied.
	 */
	void setOptionalExpansionKeyNameGelId(Long value);

	/**
	 *	Get the optional String attribute ExpansionFileName.
	 *
	 *	@return	The optional String attribute ExpansionFileName.
	 */
	String getOptionalExpansionFileName();

	/**
	 *	Set the optional String attribute ExpansionFileName.
	 *
	 *	@param value The optional String attribute ExpansionFileName value to be applied.
	 */
	void setOptionalExpansionFileName(String value);

	/**
	 *	Get the optional Long attribute ExpansionFileNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameTenantId.
	 */
	Long getOptionalExpansionFileNameTenantId();

	/**
	 *	Set the optional Long attribute ExpansionFileNameTenantId.
	 *
	 *	@param value The optional Long attribute ExpansionFileNameTenantId value to be applied.
	 */
	void setOptionalExpansionFileNameTenantId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionFileNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameGelCacheId.
	 */
	Long getOptionalExpansionFileNameGelCacheId();

	/**
	 *	Set the optional Long attribute ExpansionFileNameGelCacheId.
	 *
	 *	@param value The optional Long attribute ExpansionFileNameGelCacheId value to be applied.
	 */
	void setOptionalExpansionFileNameGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute ExpansionFileNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameGelId.
	 */
	Long getOptionalExpansionFileNameGelId();

	/**
	 *	Set the optional Long attribute ExpansionFileNameGelId.
	 *
	 *	@param value The optional Long attribute ExpansionFileNameGelId value to be applied.
	 */
	void setOptionalExpansionFileNameGelId(Long value);

}
