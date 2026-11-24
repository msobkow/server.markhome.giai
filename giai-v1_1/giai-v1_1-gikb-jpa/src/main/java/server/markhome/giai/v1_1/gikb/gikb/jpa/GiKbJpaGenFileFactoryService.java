
// Description: Java 25 Factory service implementation for GenFile JPA objects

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for GenFile JPA objects.
 */
public class GiKbJpaGenFileFactoryService
    implements IGiKbGenFileFactory
{
    public GiKbJpaGenFileFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXSrcBundleKey newByXSrcBundleKey() {
		IGiKbGenFileByXSrcBundleKey key = new GiKbJpaGenFileByXSrcBundleKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXSrcBundleKey ensureByXSrcBundleKey(IGiKbGenFileByXSrcBundleKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXSrcBundleKey) {
			return( (GiKbJpaGenFileByXSrcBundleKey)key );
		}
		else {
			GiKbJpaGenFileByXSrcBundleKey mapped = new GiKbJpaGenFileByXSrcBundleKey();
			mapped.setOptionalSourceBundleTenantId( key.getOptionalSourceBundleTenantId() );
			mapped.setOptionalSourceBundleGelCacheId( key.getOptionalSourceBundleGelCacheId() );
			mapped.setOptionalSourceBundleGelId( key.getOptionalSourceBundleGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXModNameKey newByXModNameKey() {
		IGiKbGenFileByXModNameKey key = new GiKbJpaGenFileByXModNameKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXModNameKey ensureByXModNameKey(IGiKbGenFileByXModNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXModNameKey) {
			return( (GiKbJpaGenFileByXModNameKey)key );
		}
		else {
			GiKbJpaGenFileByXModNameKey mapped = new GiKbJpaGenFileByXModNameKey();
			mapped.setOptionalModuleNameTenantId( key.getOptionalModuleNameTenantId() );
			mapped.setOptionalModuleNameGelCacheId( key.getOptionalModuleNameGelCacheId() );
			mapped.setOptionalModuleNameGelId( key.getOptionalModuleNameGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXBasePkgKey newByXBasePkgKey() {
		IGiKbGenFileByXBasePkgKey key = new GiKbJpaGenFileByXBasePkgKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXBasePkgKey ensureByXBasePkgKey(IGiKbGenFileByXBasePkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXBasePkgKey) {
			return( (GiKbJpaGenFileByXBasePkgKey)key );
		}
		else {
			GiKbJpaGenFileByXBasePkgKey mapped = new GiKbJpaGenFileByXBasePkgKey();
			mapped.setOptionalBasePackageTenantId( key.getOptionalBasePackageTenantId() );
			mapped.setOptionalBasePackageGelCacheId( key.getOptionalBasePackageGelCacheId() );
			mapped.setOptionalBasePackageGelId( key.getOptionalBasePackageGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXSubPkgKey newByXSubPkgKey() {
		IGiKbGenFileByXSubPkgKey key = new GiKbJpaGenFileByXSubPkgKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXSubPkgKey ensureByXSubPkgKey(IGiKbGenFileByXSubPkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXSubPkgKey) {
			return( (GiKbJpaGenFileByXSubPkgKey)key );
		}
		else {
			GiKbJpaGenFileByXSubPkgKey mapped = new GiKbJpaGenFileByXSubPkgKey();
			mapped.setOptionalSubPackageTenantId( key.getOptionalSubPackageTenantId() );
			mapped.setOptionalSubPackageGelCacheId( key.getOptionalSubPackageGelCacheId() );
			mapped.setOptionalSubPackageGelId( key.getOptionalSubPackageGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXExpClsNameKey newByXExpClsNameKey() {
		IGiKbGenFileByXExpClsNameKey key = new GiKbJpaGenFileByXExpClsNameKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXExpClsNameKey ensureByXExpClsNameKey(IGiKbGenFileByXExpClsNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXExpClsNameKey) {
			return( (GiKbJpaGenFileByXExpClsNameKey)key );
		}
		else {
			GiKbJpaGenFileByXExpClsNameKey mapped = new GiKbJpaGenFileByXExpClsNameKey();
			mapped.setOptionalExpansionClassNameTenantId( key.getOptionalExpansionClassNameTenantId() );
			mapped.setOptionalExpansionClassNameGelCacheId( key.getOptionalExpansionClassNameGelCacheId() );
			mapped.setOptionalExpansionClassNameGelId( key.getOptionalExpansionClassNameGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXExpKeyNameKey newByXExpKeyNameKey() {
		IGiKbGenFileByXExpKeyNameKey key = new GiKbJpaGenFileByXExpKeyNameKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXExpKeyNameKey ensureByXExpKeyNameKey(IGiKbGenFileByXExpKeyNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXExpKeyNameKey) {
			return( (GiKbJpaGenFileByXExpKeyNameKey)key );
		}
		else {
			GiKbJpaGenFileByXExpKeyNameKey mapped = new GiKbJpaGenFileByXExpKeyNameKey();
			mapped.setOptionalExpansionKeyNameTenantId( key.getOptionalExpansionKeyNameTenantId() );
			mapped.setOptionalExpansionKeyNameGelCacheId( key.getOptionalExpansionKeyNameGelCacheId() );
			mapped.setOptionalExpansionKeyNameGelId( key.getOptionalExpansionKeyNameGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFileByXExpFileNameKey newByXExpFileNameKey() {
		IGiKbGenFileByXExpFileNameKey key = new GiKbJpaGenFileByXExpFileNameKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileByXExpFileNameKey ensureByXExpFileNameKey(IGiKbGenFileByXExpFileNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenFileByXExpFileNameKey) {
			return( (GiKbJpaGenFileByXExpFileNameKey)key );
		}
		else {
			GiKbJpaGenFileByXExpFileNameKey mapped = new GiKbJpaGenFileByXExpFileNameKey();
			mapped.setOptionalExpansionFileNameTenantId( key.getOptionalExpansionFileNameTenantId() );
			mapped.setOptionalExpansionFileNameGelCacheId( key.getOptionalExpansionFileNameGelCacheId() );
			mapped.setOptionalExpansionFileNameGelId( key.getOptionalExpansionFileNameGelId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenFile newRec() {
        IGiKbGenFile rec = new GiKbJpaGenFile();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFile ensureRec(IGiKbGenFile rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGenFile) {
			return( (GiKbJpaGenFile)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbJpaGenFile mapped = new GiKbJpaGenFile();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}

    @Override
    public IGiKbGenFileH newHRec() {
        IGiKbGenFileH hrec = new GiKbJpaGenFileH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFileH ensureHRec(IGiKbGenFileH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGenFileH) {
			return( (GiKbJpaGenFileH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbJpaGenFileH mapped = new GiKbJpaGenFileH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}
}
