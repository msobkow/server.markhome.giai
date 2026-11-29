
// Description: Java 25 in-memory RAM DbIO implementation for GenFile.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGenFileTable in-memory RAM DbIO implementation
 *	for GenFile.
 */
public class GiKbRamGenFileTable
	implements IGiKbGenFileTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGenItemPKey,
				GiKbBuffGenFile > dictByPKey
		= new HashMap< IGiKbGenItemPKey,
				GiKbBuffGenFile >();
	private Map< GiKbBuffGenFileByXSrcBundleKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXSrcBundle
		= new HashMap< GiKbBuffGenFileByXSrcBundleKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXModNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXModName
		= new HashMap< GiKbBuffGenFileByXModNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXBasePkgKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXBasePkg
		= new HashMap< GiKbBuffGenFileByXBasePkgKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXSubPkgKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXSubPkg
		= new HashMap< GiKbBuffGenFileByXSubPkgKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXExpClsNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXExpClsName
		= new HashMap< GiKbBuffGenFileByXExpClsNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXExpKeyNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXExpKeyName
		= new HashMap< GiKbBuffGenFileByXExpKeyNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();
	private Map< GiKbBuffGenFileByXExpFileNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >> dictByXExpFileName
		= new HashMap< GiKbBuffGenFileByXExpFileNameKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenFile >>();

	public GiKbRamGenFileTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGenItem ensureRec(IGiKbGenItem rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGenItemFactoryService)(schema.getGiKbBuffFactory().getFactoryGenItem())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGenFile createGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile iBuff )
	{
		final String S_ProcName = "createGenFile";
		
		GiKbBuffGenFile Buff = (GiKbBuffGenFile)(schema.getTableGenRule().createGenRule( Authorization,
			iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenFileByXSrcBundleKey keyXSrcBundle = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();
		keyXSrcBundle.setOptionalSourceBundleTenantId( Buff.getOptionalSourceBundleTenantId() );
		keyXSrcBundle.setOptionalSourceBundleGelCacheId( Buff.getOptionalSourceBundleGelCacheId() );
		keyXSrcBundle.setOptionalSourceBundleGelId( Buff.getOptionalSourceBundleGelId() );

		GiKbBuffGenFileByXModNameKey keyXModName = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();
		keyXModName.setOptionalModuleNameTenantId( Buff.getOptionalModuleNameTenantId() );
		keyXModName.setOptionalModuleNameGelCacheId( Buff.getOptionalModuleNameGelCacheId() );
		keyXModName.setOptionalModuleNameGelId( Buff.getOptionalModuleNameGelId() );

		GiKbBuffGenFileByXBasePkgKey keyXBasePkg = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();
		keyXBasePkg.setOptionalBasePackageTenantId( Buff.getOptionalBasePackageTenantId() );
		keyXBasePkg.setOptionalBasePackageGelCacheId( Buff.getOptionalBasePackageGelCacheId() );
		keyXBasePkg.setOptionalBasePackageGelId( Buff.getOptionalBasePackageGelId() );

		GiKbBuffGenFileByXSubPkgKey keyXSubPkg = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();
		keyXSubPkg.setOptionalSubPackageTenantId( Buff.getOptionalSubPackageTenantId() );
		keyXSubPkg.setOptionalSubPackageGelCacheId( Buff.getOptionalSubPackageGelCacheId() );
		keyXSubPkg.setOptionalSubPackageGelId( Buff.getOptionalSubPackageGelId() );

		GiKbBuffGenFileByXExpClsNameKey keyXExpClsName = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();
		keyXExpClsName.setOptionalExpansionClassNameTenantId( Buff.getOptionalExpansionClassNameTenantId() );
		keyXExpClsName.setOptionalExpansionClassNameGelCacheId( Buff.getOptionalExpansionClassNameGelCacheId() );
		keyXExpClsName.setOptionalExpansionClassNameGelId( Buff.getOptionalExpansionClassNameGelId() );

		GiKbBuffGenFileByXExpKeyNameKey keyXExpKeyName = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();
		keyXExpKeyName.setOptionalExpansionKeyNameTenantId( Buff.getOptionalExpansionKeyNameTenantId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( Buff.getOptionalExpansionKeyNameGelCacheId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelId( Buff.getOptionalExpansionKeyNameGelId() );

		GiKbBuffGenFileByXExpFileNameKey keyXExpFileName = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();
		keyXExpFileName.setOptionalExpansionFileNameTenantId( Buff.getOptionalExpansionFileNameTenantId() );
		keyXExpFileName.setOptionalExpansionFileNameGelCacheId( Buff.getOptionalExpansionFileNameGelCacheId() );
		keyXExpFileName.setOptionalExpansionFileNameGelId( Buff.getOptionalExpansionFileNameGelId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenRule",
						"GenRule",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSrcBundle;
		if( dictByXSrcBundle.containsKey( keyXSrcBundle ) ) {
			subdictXSrcBundle = dictByXSrcBundle.get( keyXSrcBundle );
		}
		else {
			subdictXSrcBundle = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSrcBundle.put( keyXSrcBundle, subdictXSrcBundle );
		}
		subdictXSrcBundle.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXModName;
		if( dictByXModName.containsKey( keyXModName ) ) {
			subdictXModName = dictByXModName.get( keyXModName );
		}
		else {
			subdictXModName = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXModName.put( keyXModName, subdictXModName );
		}
		subdictXModName.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXBasePkg;
		if( dictByXBasePkg.containsKey( keyXBasePkg ) ) {
			subdictXBasePkg = dictByXBasePkg.get( keyXBasePkg );
		}
		else {
			subdictXBasePkg = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXBasePkg.put( keyXBasePkg, subdictXBasePkg );
		}
		subdictXBasePkg.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSubPkg;
		if( dictByXSubPkg.containsKey( keyXSubPkg ) ) {
			subdictXSubPkg = dictByXSubPkg.get( keyXSubPkg );
		}
		else {
			subdictXSubPkg = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSubPkg.put( keyXSubPkg, subdictXSubPkg );
		}
		subdictXSubPkg.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpClsName;
		if( dictByXExpClsName.containsKey( keyXExpClsName ) ) {
			subdictXExpClsName = dictByXExpClsName.get( keyXExpClsName );
		}
		else {
			subdictXExpClsName = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpClsName.put( keyXExpClsName, subdictXExpClsName );
		}
		subdictXExpClsName.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpKeyName;
		if( dictByXExpKeyName.containsKey( keyXExpKeyName ) ) {
			subdictXExpKeyName = dictByXExpKeyName.get( keyXExpKeyName );
		}
		else {
			subdictXExpKeyName = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpKeyName.put( keyXExpKeyName, subdictXExpKeyName );
		}
		subdictXExpKeyName.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpFileName;
		if( dictByXExpFileName.containsKey( keyXExpFileName ) ) {
			subdictXExpFileName = dictByXExpFileName.get( keyXExpFileName );
		}
		else {
			subdictXExpFileName = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpFileName.put( keyXExpFileName, subdictXExpFileName );
		}
		subdictXExpFileName.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGenFile.CLASS_CODE) {
				GiKbBuffGenFile retbuff = ((GiKbBuffGenFile)(schema.getGiKbBuffFactory().getFactoryGenFile().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGenFile readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testCartridgeId = CartridgeId;
			if (testCartridgeId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testItemId = ItemId;
			if (testItemId == null) {
				return( null );
			}
		}
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGenFile readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenFile buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenFile lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenFile.lockDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenFile buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenFile[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGenFile.readAllDerived";
		IGiKbGenFile[] retList = new IGiKbGenFile[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGenFile > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGenFile[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByTenantIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByCartIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByRuleTypeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByToolSetIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByScopeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGenDefIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
			GenDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByAltIdx";
		IGiKbGenItem buff = schema.getTableGenItem().readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IGiKbGenFile ) {
			return( (IGiKbGenFile)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGelExecIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByProbeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readDerivedByBodyIdx";
		IGiKbGenRule buffList[] = schema.getTableGenRule().readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenRule buff;
			ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenFile ) ) {
					filteredList.add( (IGiKbGenFile)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenFile[0] ) );
		}
	}

	@Override
	public IGiKbGenFile[] readDerivedByXSrcBundle( IGiKbAuthorization Authorization,
		Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXSrcBundle";
		GiKbBuffGenFileByXSrcBundleKey key = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();

		key.setOptionalSourceBundleTenantId( SourceBundleTenantId );
		key.setOptionalSourceBundleGelCacheId( SourceBundleGelCacheId );
		key.setOptionalSourceBundleGelId( SourceBundleGelId );
		IGiKbGenFile[] recArray;
		if( dictByXSrcBundle.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSrcBundle
				= dictByXSrcBundle.get( key );
			recArray = new IGiKbGenFile[ subdictXSrcBundle.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXSrcBundle.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSrcBundle
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSrcBundle.put( key, subdictXSrcBundle );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXModName( IGiKbAuthorization Authorization,
		Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXModName";
		GiKbBuffGenFileByXModNameKey key = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();

		key.setOptionalModuleNameTenantId( ModuleNameTenantId );
		key.setOptionalModuleNameGelCacheId( ModuleNameGelCacheId );
		key.setOptionalModuleNameGelId( ModuleNameGelId );
		IGiKbGenFile[] recArray;
		if( dictByXModName.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXModName
				= dictByXModName.get( key );
			recArray = new IGiKbGenFile[ subdictXModName.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXModName.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXModName
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXModName.put( key, subdictXModName );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXBasePkg( IGiKbAuthorization Authorization,
		Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXBasePkg";
		GiKbBuffGenFileByXBasePkgKey key = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();

		key.setOptionalBasePackageTenantId( BasePackageTenantId );
		key.setOptionalBasePackageGelCacheId( BasePackageGelCacheId );
		key.setOptionalBasePackageGelId( BasePackageGelId );
		IGiKbGenFile[] recArray;
		if( dictByXBasePkg.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXBasePkg
				= dictByXBasePkg.get( key );
			recArray = new IGiKbGenFile[ subdictXBasePkg.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXBasePkg.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXBasePkg
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXBasePkg.put( key, subdictXBasePkg );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXSubPkg( IGiKbAuthorization Authorization,
		Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXSubPkg";
		GiKbBuffGenFileByXSubPkgKey key = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();

		key.setOptionalSubPackageTenantId( SubPackageTenantId );
		key.setOptionalSubPackageGelCacheId( SubPackageGelCacheId );
		key.setOptionalSubPackageGelId( SubPackageGelId );
		IGiKbGenFile[] recArray;
		if( dictByXSubPkg.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSubPkg
				= dictByXSubPkg.get( key );
			recArray = new IGiKbGenFile[ subdictXSubPkg.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXSubPkg.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXSubPkg
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSubPkg.put( key, subdictXSubPkg );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXExpClsName( IGiKbAuthorization Authorization,
		Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXExpClsName";
		GiKbBuffGenFileByXExpClsNameKey key = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();

		key.setOptionalExpansionClassNameTenantId( ExpansionClassNameTenantId );
		key.setOptionalExpansionClassNameGelCacheId( ExpansionClassNameGelCacheId );
		key.setOptionalExpansionClassNameGelId( ExpansionClassNameGelId );
		IGiKbGenFile[] recArray;
		if( dictByXExpClsName.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpClsName
				= dictByXExpClsName.get( key );
			recArray = new IGiKbGenFile[ subdictXExpClsName.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXExpClsName.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpClsName
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpClsName.put( key, subdictXExpClsName );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXExpKeyName( IGiKbAuthorization Authorization,
		Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXExpKeyName";
		GiKbBuffGenFileByXExpKeyNameKey key = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();

		key.setOptionalExpansionKeyNameTenantId( ExpansionKeyNameTenantId );
		key.setOptionalExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheId );
		key.setOptionalExpansionKeyNameGelId( ExpansionKeyNameGelId );
		IGiKbGenFile[] recArray;
		if( dictByXExpKeyName.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpKeyName
				= dictByXExpKeyName.get( key );
			recArray = new IGiKbGenFile[ subdictXExpKeyName.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXExpKeyName.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpKeyName
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpKeyName.put( key, subdictXExpKeyName );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile[] readDerivedByXExpFileName( IGiKbAuthorization Authorization,
		Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readDerivedByXExpFileName";
		GiKbBuffGenFileByXExpFileNameKey key = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();

		key.setOptionalExpansionFileNameTenantId( ExpansionFileNameTenantId );
		key.setOptionalExpansionFileNameGelCacheId( ExpansionFileNameGelCacheId );
		key.setOptionalExpansionFileNameGelId( ExpansionFileNameGelId );
		IGiKbGenFile[] recArray;
		if( dictByXExpFileName.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpFileName
				= dictByXExpFileName.get( key );
			recArray = new IGiKbGenFile[ subdictXExpFileName.size() ];
			Iterator< GiKbBuffGenFile > iter = subdictXExpFileName.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdictXExpFileName
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpFileName.put( key, subdictXExpFileName );
			recArray = new IGiKbGenFile[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenFile readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByItemIdIdx() ";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		IGiKbGenFile buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenFile readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGenFile readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenFile.readRec";
		IGiKbGenFile buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenFile.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenFile lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGenFile buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenFile.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenFile[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGenFile.readAllRec";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByItemIdIdx() ";
		IGiKbGenFile buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenFile)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenFile[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByTenantIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByCartIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByRuleTypeIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByToolSetIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByScopeIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGenDefIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByAltIdx() ";
		IGiKbGenFile buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenFile)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenFile[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGelExecIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByProbeIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readRecByBodyIdx() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenRule.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXSrcBundle( IGiKbAuthorization Authorization,
		Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXSrcBundle() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXSrcBundle( Authorization,
			SourceBundleTenantId,
			SourceBundleGelCacheId,
			SourceBundleGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXModName( IGiKbAuthorization Authorization,
		Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXModName() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXModName( Authorization,
			ModuleNameTenantId,
			ModuleNameGelCacheId,
			ModuleNameGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXBasePkg( IGiKbAuthorization Authorization,
		Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXBasePkg() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXBasePkg( Authorization,
			BasePackageTenantId,
			BasePackageGelCacheId,
			BasePackageGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXSubPkg( IGiKbAuthorization Authorization,
		Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXSubPkg() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXSubPkg( Authorization,
			SubPackageTenantId,
			SubPackageGelCacheId,
			SubPackageGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXExpClsName( IGiKbAuthorization Authorization,
		Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXExpClsName() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXExpClsName( Authorization,
			ExpansionClassNameTenantId,
			ExpansionClassNameGelCacheId,
			ExpansionClassNameGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXExpKeyName( IGiKbAuthorization Authorization,
		Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXExpKeyName() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXExpKeyName( Authorization,
			ExpansionKeyNameTenantId,
			ExpansionKeyNameGelCacheId,
			ExpansionKeyNameGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile[] readRecByXExpFileName( IGiKbAuthorization Authorization,
		Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		final String S_ProcName = "GiKbRamGenFile.readRecByXExpFileName() ";
		IGiKbGenFile buff;
		ArrayList<IGiKbGenFile> filteredList = new ArrayList<IGiKbGenFile>();
		IGiKbGenFile[] buffList = readDerivedByXExpFileName( Authorization,
			ExpansionFileNameTenantId,
			ExpansionFileNameGelCacheId,
			ExpansionFileNameGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenFile.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenFile)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenFile[0] ) );
	}

	@Override
	public IGiKbGenFile updateGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile iBuff )
	{
		GiKbBuffGenFile Buff = (GiKbBuffGenFile)(schema.getTableGenRule().updateGenRule( Authorization,	iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenFile existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGenFile",
				"Existing record not found",
				"Existing record not found",
				"GenFile",
				"GenFile",
				pkey );
		}
		GiKbBuffGenFileByXSrcBundleKey existingKeyXSrcBundle = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();
		existingKeyXSrcBundle.setOptionalSourceBundleTenantId( existing.getOptionalSourceBundleTenantId() );
		existingKeyXSrcBundle.setOptionalSourceBundleGelCacheId( existing.getOptionalSourceBundleGelCacheId() );
		existingKeyXSrcBundle.setOptionalSourceBundleGelId( existing.getOptionalSourceBundleGelId() );

		GiKbBuffGenFileByXSrcBundleKey newKeyXSrcBundle = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();
		newKeyXSrcBundle.setOptionalSourceBundleTenantId( Buff.getOptionalSourceBundleTenantId() );
		newKeyXSrcBundle.setOptionalSourceBundleGelCacheId( Buff.getOptionalSourceBundleGelCacheId() );
		newKeyXSrcBundle.setOptionalSourceBundleGelId( Buff.getOptionalSourceBundleGelId() );

		GiKbBuffGenFileByXModNameKey existingKeyXModName = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();
		existingKeyXModName.setOptionalModuleNameTenantId( existing.getOptionalModuleNameTenantId() );
		existingKeyXModName.setOptionalModuleNameGelCacheId( existing.getOptionalModuleNameGelCacheId() );
		existingKeyXModName.setOptionalModuleNameGelId( existing.getOptionalModuleNameGelId() );

		GiKbBuffGenFileByXModNameKey newKeyXModName = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();
		newKeyXModName.setOptionalModuleNameTenantId( Buff.getOptionalModuleNameTenantId() );
		newKeyXModName.setOptionalModuleNameGelCacheId( Buff.getOptionalModuleNameGelCacheId() );
		newKeyXModName.setOptionalModuleNameGelId( Buff.getOptionalModuleNameGelId() );

		GiKbBuffGenFileByXBasePkgKey existingKeyXBasePkg = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();
		existingKeyXBasePkg.setOptionalBasePackageTenantId( existing.getOptionalBasePackageTenantId() );
		existingKeyXBasePkg.setOptionalBasePackageGelCacheId( existing.getOptionalBasePackageGelCacheId() );
		existingKeyXBasePkg.setOptionalBasePackageGelId( existing.getOptionalBasePackageGelId() );

		GiKbBuffGenFileByXBasePkgKey newKeyXBasePkg = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();
		newKeyXBasePkg.setOptionalBasePackageTenantId( Buff.getOptionalBasePackageTenantId() );
		newKeyXBasePkg.setOptionalBasePackageGelCacheId( Buff.getOptionalBasePackageGelCacheId() );
		newKeyXBasePkg.setOptionalBasePackageGelId( Buff.getOptionalBasePackageGelId() );

		GiKbBuffGenFileByXSubPkgKey existingKeyXSubPkg = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();
		existingKeyXSubPkg.setOptionalSubPackageTenantId( existing.getOptionalSubPackageTenantId() );
		existingKeyXSubPkg.setOptionalSubPackageGelCacheId( existing.getOptionalSubPackageGelCacheId() );
		existingKeyXSubPkg.setOptionalSubPackageGelId( existing.getOptionalSubPackageGelId() );

		GiKbBuffGenFileByXSubPkgKey newKeyXSubPkg = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();
		newKeyXSubPkg.setOptionalSubPackageTenantId( Buff.getOptionalSubPackageTenantId() );
		newKeyXSubPkg.setOptionalSubPackageGelCacheId( Buff.getOptionalSubPackageGelCacheId() );
		newKeyXSubPkg.setOptionalSubPackageGelId( Buff.getOptionalSubPackageGelId() );

		GiKbBuffGenFileByXExpClsNameKey existingKeyXExpClsName = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();
		existingKeyXExpClsName.setOptionalExpansionClassNameTenantId( existing.getOptionalExpansionClassNameTenantId() );
		existingKeyXExpClsName.setOptionalExpansionClassNameGelCacheId( existing.getOptionalExpansionClassNameGelCacheId() );
		existingKeyXExpClsName.setOptionalExpansionClassNameGelId( existing.getOptionalExpansionClassNameGelId() );

		GiKbBuffGenFileByXExpClsNameKey newKeyXExpClsName = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();
		newKeyXExpClsName.setOptionalExpansionClassNameTenantId( Buff.getOptionalExpansionClassNameTenantId() );
		newKeyXExpClsName.setOptionalExpansionClassNameGelCacheId( Buff.getOptionalExpansionClassNameGelCacheId() );
		newKeyXExpClsName.setOptionalExpansionClassNameGelId( Buff.getOptionalExpansionClassNameGelId() );

		GiKbBuffGenFileByXExpKeyNameKey existingKeyXExpKeyName = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();
		existingKeyXExpKeyName.setOptionalExpansionKeyNameTenantId( existing.getOptionalExpansionKeyNameTenantId() );
		existingKeyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( existing.getOptionalExpansionKeyNameGelCacheId() );
		existingKeyXExpKeyName.setOptionalExpansionKeyNameGelId( existing.getOptionalExpansionKeyNameGelId() );

		GiKbBuffGenFileByXExpKeyNameKey newKeyXExpKeyName = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();
		newKeyXExpKeyName.setOptionalExpansionKeyNameTenantId( Buff.getOptionalExpansionKeyNameTenantId() );
		newKeyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( Buff.getOptionalExpansionKeyNameGelCacheId() );
		newKeyXExpKeyName.setOptionalExpansionKeyNameGelId( Buff.getOptionalExpansionKeyNameGelId() );

		GiKbBuffGenFileByXExpFileNameKey existingKeyXExpFileName = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();
		existingKeyXExpFileName.setOptionalExpansionFileNameTenantId( existing.getOptionalExpansionFileNameTenantId() );
		existingKeyXExpFileName.setOptionalExpansionFileNameGelCacheId( existing.getOptionalExpansionFileNameGelCacheId() );
		existingKeyXExpFileName.setOptionalExpansionFileNameGelId( existing.getOptionalExpansionFileNameGelId() );

		GiKbBuffGenFileByXExpFileNameKey newKeyXExpFileName = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();
		newKeyXExpFileName.setOptionalExpansionFileNameTenantId( Buff.getOptionalExpansionFileNameTenantId() );
		newKeyXExpFileName.setOptionalExpansionFileNameGelCacheId( Buff.getOptionalExpansionFileNameGelCacheId() );
		newKeyXExpFileName.setOptionalExpansionFileNameGelId( Buff.getOptionalExpansionFileNameGelId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenFile",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenRule",
						"GenRule",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByXSrcBundle.get( existingKeyXSrcBundle );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXSrcBundle.containsKey( newKeyXSrcBundle ) ) {
			subdict = dictByXSrcBundle.get( newKeyXSrcBundle );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSrcBundle.put( newKeyXSrcBundle, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXModName.get( existingKeyXModName );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXModName.containsKey( newKeyXModName ) ) {
			subdict = dictByXModName.get( newKeyXModName );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXModName.put( newKeyXModName, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXBasePkg.get( existingKeyXBasePkg );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXBasePkg.containsKey( newKeyXBasePkg ) ) {
			subdict = dictByXBasePkg.get( newKeyXBasePkg );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXBasePkg.put( newKeyXBasePkg, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXSubPkg.get( existingKeyXSubPkg );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXSubPkg.containsKey( newKeyXSubPkg ) ) {
			subdict = dictByXSubPkg.get( newKeyXSubPkg );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXSubPkg.put( newKeyXSubPkg, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXExpClsName.get( existingKeyXExpClsName );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXExpClsName.containsKey( newKeyXExpClsName ) ) {
			subdict = dictByXExpClsName.get( newKeyXExpClsName );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpClsName.put( newKeyXExpClsName, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXExpKeyName.get( existingKeyXExpKeyName );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXExpKeyName.containsKey( newKeyXExpKeyName ) ) {
			subdict = dictByXExpKeyName.get( newKeyXExpKeyName );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpKeyName.put( newKeyXExpKeyName, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByXExpFileName.get( existingKeyXExpFileName );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByXExpFileName.containsKey( newKeyXExpFileName ) ) {
			subdict = dictByXExpFileName.get( newKeyXExpFileName );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenFile >();
			dictByXExpFileName.put( newKeyXExpFileName, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile iBuff )
	{
		final String S_ProcName = "GiKbRamGenFileTable.deleteGenFile() ";
		GiKbBuffGenFile Buff = (GiKbBuffGenFile)ensureRec(iBuff);
		int classCode;
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(Buff.getPKey());
		GiKbBuffGenFile existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGenFile",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalSourceBundleTenantId(),
						existing.getOptionalSourceBundleGelCacheId(),
						existing.getOptionalSourceBundleGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalSourceBundleTenantId(),
						existing.getOptionalSourceBundleGelCacheId(),
						existing.getOptionalSourceBundleGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalBasePackageTenantId(),
						existing.getOptionalBasePackageGelCacheId(),
						existing.getOptionalBasePackageGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalBasePackageTenantId(),
						existing.getOptionalBasePackageGelCacheId(),
						existing.getOptionalBasePackageGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalModuleNameTenantId(),
						existing.getOptionalModuleNameGelCacheId(),
						existing.getOptionalModuleNameGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalModuleNameTenantId(),
						existing.getOptionalModuleNameGelCacheId(),
						existing.getOptionalModuleNameGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalSubPackageTenantId(),
						existing.getOptionalSubPackageGelCacheId(),
						existing.getOptionalSubPackageGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalSubPackageTenantId(),
						existing.getOptionalSubPackageGelCacheId(),
						existing.getOptionalSubPackageGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalExpansionClassNameTenantId(),
						existing.getOptionalExpansionClassNameGelCacheId(),
						existing.getOptionalExpansionClassNameGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalExpansionClassNameTenantId(),
						existing.getOptionalExpansionClassNameGelCacheId(),
						existing.getOptionalExpansionClassNameGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalExpansionKeyNameTenantId(),
						existing.getOptionalExpansionKeyNameGelCacheId(),
						existing.getOptionalExpansionKeyNameGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalExpansionKeyNameTenantId(),
						existing.getOptionalExpansionKeyNameGelCacheId(),
						existing.getOptionalExpansionKeyNameGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalExpansionFileNameTenantId(),
						existing.getOptionalExpansionFileNameGelCacheId(),
						existing.getOptionalExpansionFileNameGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalExpansionFileNameTenantId(),
						existing.getOptionalExpansionFileNameGelCacheId(),
						existing.getOptionalExpansionFileNameGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );
		}
		GiKbBuffGenFileByXSrcBundleKey keyXSrcBundle = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();
		keyXSrcBundle.setOptionalSourceBundleTenantId( existing.getOptionalSourceBundleTenantId() );
		keyXSrcBundle.setOptionalSourceBundleGelCacheId( existing.getOptionalSourceBundleGelCacheId() );
		keyXSrcBundle.setOptionalSourceBundleGelId( existing.getOptionalSourceBundleGelId() );

		GiKbBuffGenFileByXModNameKey keyXModName = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();
		keyXModName.setOptionalModuleNameTenantId( existing.getOptionalModuleNameTenantId() );
		keyXModName.setOptionalModuleNameGelCacheId( existing.getOptionalModuleNameGelCacheId() );
		keyXModName.setOptionalModuleNameGelId( existing.getOptionalModuleNameGelId() );

		GiKbBuffGenFileByXBasePkgKey keyXBasePkg = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();
		keyXBasePkg.setOptionalBasePackageTenantId( existing.getOptionalBasePackageTenantId() );
		keyXBasePkg.setOptionalBasePackageGelCacheId( existing.getOptionalBasePackageGelCacheId() );
		keyXBasePkg.setOptionalBasePackageGelId( existing.getOptionalBasePackageGelId() );

		GiKbBuffGenFileByXSubPkgKey keyXSubPkg = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();
		keyXSubPkg.setOptionalSubPackageTenantId( existing.getOptionalSubPackageTenantId() );
		keyXSubPkg.setOptionalSubPackageGelCacheId( existing.getOptionalSubPackageGelCacheId() );
		keyXSubPkg.setOptionalSubPackageGelId( existing.getOptionalSubPackageGelId() );

		GiKbBuffGenFileByXExpClsNameKey keyXExpClsName = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();
		keyXExpClsName.setOptionalExpansionClassNameTenantId( existing.getOptionalExpansionClassNameTenantId() );
		keyXExpClsName.setOptionalExpansionClassNameGelCacheId( existing.getOptionalExpansionClassNameGelCacheId() );
		keyXExpClsName.setOptionalExpansionClassNameGelId( existing.getOptionalExpansionClassNameGelId() );

		GiKbBuffGenFileByXExpKeyNameKey keyXExpKeyName = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();
		keyXExpKeyName.setOptionalExpansionKeyNameTenantId( existing.getOptionalExpansionKeyNameTenantId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( existing.getOptionalExpansionKeyNameGelCacheId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelId( existing.getOptionalExpansionKeyNameGelId() );

		GiKbBuffGenFileByXExpFileNameKey keyXExpFileName = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();
		keyXExpFileName.setOptionalExpansionFileNameTenantId( existing.getOptionalExpansionFileNameTenantId() );
		keyXExpFileName.setOptionalExpansionFileNameGelCacheId( existing.getOptionalExpansionFileNameGelCacheId() );
		keyXExpFileName.setOptionalExpansionFileNameGelId( existing.getOptionalExpansionFileNameGelId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGenItemPKey, GiKbBuffGenFile > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByXSrcBundle.get( keyXSrcBundle );
		subdict.remove( pkey );

		subdict = dictByXModName.get( keyXModName );
		subdict.remove( pkey );

		subdict = dictByXBasePkg.get( keyXBasePkg );
		subdict.remove( pkey );

		subdict = dictByXSubPkg.get( keyXSubPkg );
		subdict.remove( pkey );

		subdict = dictByXExpClsName.get( keyXExpClsName );
		subdict.remove( pkey );

		subdict = dictByXExpKeyName.get( keyXExpKeyName );
		subdict.remove( pkey );

		subdict = dictByXExpFileName.get( keyXExpFileName );
		subdict.remove( pkey );

		schema.getTableGenRule().deleteGenRule( Authorization,
			Buff );
	}
	@Override
	public void deleteGenFileByXSrcBundle( IGiKbAuthorization Authorization,
		Long argSourceBundleTenantId,
		Long argSourceBundleGelCacheId,
		Long argSourceBundleGelId )
	{
		GiKbBuffGenFileByXSrcBundleKey key = (GiKbBuffGenFileByXSrcBundleKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSrcBundleKey();
		key.setOptionalSourceBundleTenantId( argSourceBundleTenantId );
		key.setOptionalSourceBundleGelCacheId( argSourceBundleGelCacheId );
		key.setOptionalSourceBundleGelId( argSourceBundleGelId );
		deleteGenFileByXSrcBundle( Authorization, key );
	}

	@Override
	public void deleteGenFileByXSrcBundle( IGiKbAuthorization Authorization,
		IGiKbGenFileByXSrcBundleKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalSourceBundleTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSourceBundleGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSourceBundleGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXModName( IGiKbAuthorization Authorization,
		Long argModuleNameTenantId,
		Long argModuleNameGelCacheId,
		Long argModuleNameGelId )
	{
		GiKbBuffGenFileByXModNameKey key = (GiKbBuffGenFileByXModNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXModNameKey();
		key.setOptionalModuleNameTenantId( argModuleNameTenantId );
		key.setOptionalModuleNameGelCacheId( argModuleNameGelCacheId );
		key.setOptionalModuleNameGelId( argModuleNameGelId );
		deleteGenFileByXModName( Authorization, key );
	}

	@Override
	public void deleteGenFileByXModName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXModNameKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalModuleNameTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalModuleNameGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalModuleNameGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXBasePkg( IGiKbAuthorization Authorization,
		Long argBasePackageTenantId,
		Long argBasePackageGelCacheId,
		Long argBasePackageGelId )
	{
		GiKbBuffGenFileByXBasePkgKey key = (GiKbBuffGenFileByXBasePkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXBasePkgKey();
		key.setOptionalBasePackageTenantId( argBasePackageTenantId );
		key.setOptionalBasePackageGelCacheId( argBasePackageGelCacheId );
		key.setOptionalBasePackageGelId( argBasePackageGelId );
		deleteGenFileByXBasePkg( Authorization, key );
	}

	@Override
	public void deleteGenFileByXBasePkg( IGiKbAuthorization Authorization,
		IGiKbGenFileByXBasePkgKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBasePackageTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBasePackageGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBasePackageGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXSubPkg( IGiKbAuthorization Authorization,
		Long argSubPackageTenantId,
		Long argSubPackageGelCacheId,
		Long argSubPackageGelId )
	{
		GiKbBuffGenFileByXSubPkgKey key = (GiKbBuffGenFileByXSubPkgKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXSubPkgKey();
		key.setOptionalSubPackageTenantId( argSubPackageTenantId );
		key.setOptionalSubPackageGelCacheId( argSubPackageGelCacheId );
		key.setOptionalSubPackageGelId( argSubPackageGelId );
		deleteGenFileByXSubPkg( Authorization, key );
	}

	@Override
	public void deleteGenFileByXSubPkg( IGiKbAuthorization Authorization,
		IGiKbGenFileByXSubPkgKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalSubPackageTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSubPackageGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalSubPackageGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXExpClsName( IGiKbAuthorization Authorization,
		Long argExpansionClassNameTenantId,
		Long argExpansionClassNameGelCacheId,
		Long argExpansionClassNameGelId )
	{
		GiKbBuffGenFileByXExpClsNameKey key = (GiKbBuffGenFileByXExpClsNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpClsNameKey();
		key.setOptionalExpansionClassNameTenantId( argExpansionClassNameTenantId );
		key.setOptionalExpansionClassNameGelCacheId( argExpansionClassNameGelCacheId );
		key.setOptionalExpansionClassNameGelId( argExpansionClassNameGelId );
		deleteGenFileByXExpClsName( Authorization, key );
	}

	@Override
	public void deleteGenFileByXExpClsName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpClsNameKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpansionClassNameTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionClassNameGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionClassNameGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXExpKeyName( IGiKbAuthorization Authorization,
		Long argExpansionKeyNameTenantId,
		Long argExpansionKeyNameGelCacheId,
		Long argExpansionKeyNameGelId )
	{
		GiKbBuffGenFileByXExpKeyNameKey key = (GiKbBuffGenFileByXExpKeyNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpKeyNameKey();
		key.setOptionalExpansionKeyNameTenantId( argExpansionKeyNameTenantId );
		key.setOptionalExpansionKeyNameGelCacheId( argExpansionKeyNameGelCacheId );
		key.setOptionalExpansionKeyNameGelId( argExpansionKeyNameGelId );
		deleteGenFileByXExpKeyName( Authorization, key );
	}

	@Override
	public void deleteGenFileByXExpKeyName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpKeyNameKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpansionKeyNameTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionKeyNameGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionKeyNameGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByXExpFileName( IGiKbAuthorization Authorization,
		Long argExpansionFileNameTenantId,
		Long argExpansionFileNameGelCacheId,
		Long argExpansionFileNameGelId )
	{
		GiKbBuffGenFileByXExpFileNameKey key = (GiKbBuffGenFileByXExpFileNameKey)schema.getGiKbBuffFactory().getFactoryGenFile().newByXExpFileNameKey();
		key.setOptionalExpansionFileNameTenantId( argExpansionFileNameTenantId );
		key.setOptionalExpansionFileNameGelCacheId( argExpansionFileNameGelCacheId );
		key.setOptionalExpansionFileNameGelId( argExpansionFileNameGelId );
		deleteGenFileByXExpFileName( Authorization, key );
	}

	@Override
	public void deleteGenFileByXExpFileName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpFileNameKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpansionFileNameTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionFileNameGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalExpansionFileNameGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		GiKbBuffGenRuleByBodyIdxKey key = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( argBodyTenantId );
		key.setOptionalBodyGelCacheId( argBodyGelCacheId );
		key.setOptionalBodyGelId( argBodyGelId );
		deleteGenFileByBodyIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByBodyIdx( IGiKbAuthorization Authorization,
		IGiKbGenRuleByBodyIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBodyTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		deleteGenFileByItemIdIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		GiKbBuffGenItemPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGenFile cur;
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenFileByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenFileByCartIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenFileByRuleTypeIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenFileByToolSetIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenFileByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenFileByGenDefIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		GiKbBuffGenItemByAltIdxKey key = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( argName );
		key.setRequiredToolSetId( argToolSetId );
		key.setOptionalScopeDefId( argScopeDefId );
		key.setRequiredGenDefId( argGenDefId );
		deleteGenFileByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenFileByGelExecIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalGelExecutableTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}

	@Override
	public void deleteGenFileByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenFileByProbeIdx( Authorization, key );
	}

	@Override
	public void deleteGenFileByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		GiKbBuffGenFile cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalProbeTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeCartridgeId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeGenItemId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenFile> matchSet = new LinkedList<GiKbBuffGenFile>();
		Iterator<GiKbBuffGenFile> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenFile> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenFile)(schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenFile( Authorization, cur );
		}
	}
}
