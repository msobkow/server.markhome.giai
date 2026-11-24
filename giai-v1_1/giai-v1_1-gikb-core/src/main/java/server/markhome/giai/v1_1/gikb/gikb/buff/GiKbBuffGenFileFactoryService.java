
// Description: Java 25 Factory service implementation for GenFile buffers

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for GenFile buffers.
 */
@Service("gikb11BuffGenFileFactoryService")
public class GiKbBuffGenFileFactoryService
	implements IGiKbGenFileFactory
{
	public GiKbBuffGenFileFactoryService() {
	}

	@Override
	public IGiKbGenFileByXSrcBundleKey newByXSrcBundleKey() {
		IGiKbGenFileByXSrcBundleKey key =
			new GiKbBuffGenFileByXSrcBundleKey();
		return( key );
	}

	public GiKbBuffGenFileByXSrcBundleKey ensureByXSrcBundleKey(IGiKbGenFileByXSrcBundleKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXSrcBundleKey) {
			return( (GiKbBuffGenFileByXSrcBundleKey)key );
		}
		else {
			GiKbBuffGenFileByXSrcBundleKey mapped = new GiKbBuffGenFileByXSrcBundleKey();
			mapped.setOptionalSourceBundleTenantId( key.getOptionalSourceBundleTenantId() );
			mapped.setOptionalSourceBundleGelCacheId( key.getOptionalSourceBundleGelCacheId() );
			mapped.setOptionalSourceBundleGelId( key.getOptionalSourceBundleGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXModNameKey newByXModNameKey() {
		IGiKbGenFileByXModNameKey key =
			new GiKbBuffGenFileByXModNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXModNameKey ensureByXModNameKey(IGiKbGenFileByXModNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXModNameKey) {
			return( (GiKbBuffGenFileByXModNameKey)key );
		}
		else {
			GiKbBuffGenFileByXModNameKey mapped = new GiKbBuffGenFileByXModNameKey();
			mapped.setOptionalModuleNameTenantId( key.getOptionalModuleNameTenantId() );
			mapped.setOptionalModuleNameGelCacheId( key.getOptionalModuleNameGelCacheId() );
			mapped.setOptionalModuleNameGelId( key.getOptionalModuleNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXBasePkgKey newByXBasePkgKey() {
		IGiKbGenFileByXBasePkgKey key =
			new GiKbBuffGenFileByXBasePkgKey();
		return( key );
	}

	public GiKbBuffGenFileByXBasePkgKey ensureByXBasePkgKey(IGiKbGenFileByXBasePkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXBasePkgKey) {
			return( (GiKbBuffGenFileByXBasePkgKey)key );
		}
		else {
			GiKbBuffGenFileByXBasePkgKey mapped = new GiKbBuffGenFileByXBasePkgKey();
			mapped.setOptionalBasePackageTenantId( key.getOptionalBasePackageTenantId() );
			mapped.setOptionalBasePackageGelCacheId( key.getOptionalBasePackageGelCacheId() );
			mapped.setOptionalBasePackageGelId( key.getOptionalBasePackageGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXSubPkgKey newByXSubPkgKey() {
		IGiKbGenFileByXSubPkgKey key =
			new GiKbBuffGenFileByXSubPkgKey();
		return( key );
	}

	public GiKbBuffGenFileByXSubPkgKey ensureByXSubPkgKey(IGiKbGenFileByXSubPkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXSubPkgKey) {
			return( (GiKbBuffGenFileByXSubPkgKey)key );
		}
		else {
			GiKbBuffGenFileByXSubPkgKey mapped = new GiKbBuffGenFileByXSubPkgKey();
			mapped.setOptionalSubPackageTenantId( key.getOptionalSubPackageTenantId() );
			mapped.setOptionalSubPackageGelCacheId( key.getOptionalSubPackageGelCacheId() );
			mapped.setOptionalSubPackageGelId( key.getOptionalSubPackageGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpClsNameKey newByXExpClsNameKey() {
		IGiKbGenFileByXExpClsNameKey key =
			new GiKbBuffGenFileByXExpClsNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpClsNameKey ensureByXExpClsNameKey(IGiKbGenFileByXExpClsNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpClsNameKey) {
			return( (GiKbBuffGenFileByXExpClsNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpClsNameKey mapped = new GiKbBuffGenFileByXExpClsNameKey();
			mapped.setOptionalExpansionClassNameTenantId( key.getOptionalExpansionClassNameTenantId() );
			mapped.setOptionalExpansionClassNameGelCacheId( key.getOptionalExpansionClassNameGelCacheId() );
			mapped.setOptionalExpansionClassNameGelId( key.getOptionalExpansionClassNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpKeyNameKey newByXExpKeyNameKey() {
		IGiKbGenFileByXExpKeyNameKey key =
			new GiKbBuffGenFileByXExpKeyNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpKeyNameKey ensureByXExpKeyNameKey(IGiKbGenFileByXExpKeyNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpKeyNameKey) {
			return( (GiKbBuffGenFileByXExpKeyNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpKeyNameKey mapped = new GiKbBuffGenFileByXExpKeyNameKey();
			mapped.setOptionalExpansionKeyNameTenantId( key.getOptionalExpansionKeyNameTenantId() );
			mapped.setOptionalExpansionKeyNameGelCacheId( key.getOptionalExpansionKeyNameGelCacheId() );
			mapped.setOptionalExpansionKeyNameGelId( key.getOptionalExpansionKeyNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpFileNameKey newByXExpFileNameKey() {
		IGiKbGenFileByXExpFileNameKey key =
			new GiKbBuffGenFileByXExpFileNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpFileNameKey ensureByXExpFileNameKey(IGiKbGenFileByXExpFileNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpFileNameKey) {
			return( (GiKbBuffGenFileByXExpFileNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpFileNameKey mapped = new GiKbBuffGenFileByXExpFileNameKey();
			mapped.setOptionalExpansionFileNameTenantId( key.getOptionalExpansionFileNameTenantId() );
			mapped.setOptionalExpansionFileNameGelCacheId( key.getOptionalExpansionFileNameGelCacheId() );
			mapped.setOptionalExpansionFileNameGelId( key.getOptionalExpansionFileNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFile newRec() {
		IGiKbGenFile rec =
			new GiKbBuffGenFile();
		return( rec );
	}

	public GiKbBuffGenFile ensureRec(IGiKbGenFile rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGenFile) {
			return ((GiKbBuffGenFile)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFile mapped = new GiKbBuffGenFile();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}

	@Override
	public IGiKbGenFileH newHRec() {
		IGiKbGenFileH hrec =
			new GiKbBuffGenFileH();
		return( hrec );
	}

	public GiKbBuffGenFileH ensureHRec(IGiKbGenFileH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGenFileH) {
			return ((GiKbBuffGenFileH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFileH mapped = new GiKbBuffGenFileH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}
}
