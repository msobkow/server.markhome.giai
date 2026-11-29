
// Description: Java 25 in-memory RAM DbIO implementation for MajorVersion.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.internet.internetram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	InterNetRamMajorVersionTable in-memory RAM DbIO implementation
 *	for MajorVersion.
 */
public class InterNetRamMajorVersionTable
	implements IInterNetMajorVersionTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffMajorVersion > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffMajorVersion >();
	private Map< InterNetBuffMajorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMajorVersion >> dictByTenantIdx
		= new HashMap< InterNetBuffMajorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMajorVersion >>();
	private Map< InterNetBuffMajorVersionBySubProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMajorVersion >> dictBySubProjectIdx
		= new HashMap< InterNetBuffMajorVersionBySubProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMajorVersion >>();
	private Map< InterNetBuffMajorVersionByNameIdxKey,
			InterNetBuffMajorVersion > dictByNameIdx
		= new HashMap< InterNetBuffMajorVersionByNameIdxKey,
			InterNetBuffMajorVersion >();

	public InterNetRamMajorVersionTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffMajorVersion ensureRec(IInterNetMajorVersion rec) {
		return (((InterNetBuffMajorVersionFactoryService)(schema.getInterNetBuffFactory().getFactoryMajorVersion())).ensureRec(rec));
	}

	@Override
	public IInterNetMajorVersion createMajorVersion( ISecureAuthorization Authorization,
		IInterNetMajorVersion iBuff )
	{
		final String S_ProcName = "createMajorVersion";
		
		InterNetBuffMajorVersion Buff = (InterNetBuffMajorVersion)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextMajorVersionIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffMajorVersionByTenantIdxKey keyTenantIdx = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffMajorVersionBySubProjectIdxKey keySubProjectIdx = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		keySubProjectIdx.setRequiredSubProjectId( Buff.getRequiredSubProjectId() );

		InterNetBuffMajorVersionByNameIdxKey keyNameIdx = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredSubProjectId( Buff.getRequiredSubProjectId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"MajorVersionNameIdx",
				"MajorVersionNameIdx",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSubProject().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSubProjectId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ParentSubProject",
						"ParentSubProject",
						"SubProject",
						"SubProject",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictSubProjectIdx;
		if( dictBySubProjectIdx.containsKey( keySubProjectIdx ) ) {
			subdictSubProjectIdx = dictBySubProjectIdx.get( keySubProjectIdx );
		}
		else {
			subdictSubProjectIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictBySubProjectIdx.put( keySubProjectIdx, subdictSubProjectIdx );
		}
		subdictSubProjectIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetMajorVersion.CLASS_CODE) {
				InterNetBuffMajorVersion retbuff = ((InterNetBuffMajorVersion)(schema.getInterNetBuffFactory().getFactoryMajorVersion().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetMajorVersion readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readDerived";
		IInterNetMajorVersion buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMajorVersion.lockDerived";
		IInterNetMajorVersion buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamMajorVersion.readAllDerived";
		IInterNetMajorVersion[] retList = new IInterNetMajorVersion[ dictByPKey.values().size() ];
		Iterator< InterNetBuffMajorVersion > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetMajorVersion[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readDerivedByTenantIdx";
		InterNetBuffMajorVersionByTenantIdxKey key = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetMajorVersion[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetMajorVersion[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffMajorVersion > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetMajorVersion[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetMajorVersion[] readDerivedBySubProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SubProjectId )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readDerivedBySubProjectIdx";
		InterNetBuffMajorVersionBySubProjectIdxKey key = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();

		key.setRequiredSubProjectId( SubProjectId );
		IInterNetMajorVersion[] recArray;
		if( dictBySubProjectIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictSubProjectIdx
				= dictBySubProjectIdx.get( key );
			recArray = new IInterNetMajorVersion[ subdictSubProjectIdx.size() ];
			Iterator< InterNetBuffMajorVersion > iter = subdictSubProjectIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdictSubProjectIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictBySubProjectIdx.put( key, subdictSubProjectIdx );
			recArray = new IInterNetMajorVersion[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetMajorVersion readDerivedByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SubProjectId,
		String Name )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readDerivedByNameIdx";
		InterNetBuffMajorVersionByNameIdxKey key = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();

		key.setRequiredSubProjectId( SubProjectId );
		key.setRequiredName( Name );
		IInterNetMajorVersion buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readDerivedByIdIdx() ";
		IInterNetMajorVersion buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readRec";
		IInterNetMajorVersion buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMajorVersion.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetMajorVersion buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMajorVersion.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMajorVersion[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readAllRec";
		IInterNetMajorVersion buff;
		ArrayList<IInterNetMajorVersion> filteredList = new ArrayList<IInterNetMajorVersion>();
		IInterNetMajorVersion[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMajorVersion.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetMajorVersion[0] ) );
	}

	@Override
	public IInterNetMajorVersion readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readRecByIdIdx() ";
		IInterNetMajorVersion buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMajorVersion.CLASS_CODE ) ) {
			return( (IInterNetMajorVersion)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetMajorVersion[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readRecByTenantIdx() ";
		IInterNetMajorVersion buff;
		ArrayList<IInterNetMajorVersion> filteredList = new ArrayList<IInterNetMajorVersion>();
		IInterNetMajorVersion[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMajorVersion.CLASS_CODE ) ) {
				filteredList.add( (IInterNetMajorVersion)buff );
			}
		}
		return( filteredList.toArray( new IInterNetMajorVersion[0] ) );
	}

	@Override
	public IInterNetMajorVersion[] readRecBySubProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SubProjectId )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readRecBySubProjectIdx() ";
		IInterNetMajorVersion buff;
		ArrayList<IInterNetMajorVersion> filteredList = new ArrayList<IInterNetMajorVersion>();
		IInterNetMajorVersion[] buffList = readDerivedBySubProjectIdx( Authorization,
			SubProjectId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMajorVersion.CLASS_CODE ) ) {
				filteredList.add( (IInterNetMajorVersion)buff );
			}
		}
		return( filteredList.toArray( new IInterNetMajorVersion[0] ) );
	}

	@Override
	public IInterNetMajorVersion readRecByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SubProjectId,
		String Name )
	{
		final String S_ProcName = "InterNetRamMajorVersion.readRecByNameIdx() ";
		IInterNetMajorVersion buff = readDerivedByNameIdx( Authorization,
			SubProjectId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMajorVersion.CLASS_CODE ) ) {
			return( (IInterNetMajorVersion)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetMajorVersion updateMajorVersion( ISecureAuthorization Authorization,
		IInterNetMajorVersion iBuff )
	{
		InterNetBuffMajorVersion Buff = (InterNetBuffMajorVersion)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffMajorVersion existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateMajorVersion",
				"Existing record not found",
				"Existing record not found",
				"MajorVersion",
				"MajorVersion",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateMajorVersion",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffMajorVersionByTenantIdxKey existingKeyTenantIdx = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffMajorVersionByTenantIdxKey newKeyTenantIdx = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffMajorVersionBySubProjectIdxKey existingKeySubProjectIdx = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		existingKeySubProjectIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );

		InterNetBuffMajorVersionBySubProjectIdxKey newKeySubProjectIdx = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		newKeySubProjectIdx.setRequiredSubProjectId( Buff.getRequiredSubProjectId() );

		InterNetBuffMajorVersionByNameIdxKey existingKeyNameIdx = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();
		existingKeyNameIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffMajorVersionByNameIdxKey newKeyNameIdx = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();
		newKeyNameIdx.setRequiredSubProjectId( Buff.getRequiredSubProjectId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateMajorVersion",
					"MajorVersionNameIdx",
					"MajorVersionNameIdx",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateMajorVersion",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSubProject().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSubProjectId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateMajorVersion",
						"Container",
						"Container",
						"ParentSubProject",
						"ParentSubProject",
						"SubProject",
						"SubProject",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySubProjectIdx.get( existingKeySubProjectIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySubProjectIdx.containsKey( newKeySubProjectIdx ) ) {
			subdict = dictBySubProjectIdx.get( newKeySubProjectIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion >();
			dictBySubProjectIdx.put( newKeySubProjectIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteMajorVersion( ISecureAuthorization Authorization,
		IInterNetMajorVersion iBuff )
	{
		final String S_ProcName = "InterNetRamMajorVersionTable.deleteMajorVersion() ";
		InterNetBuffMajorVersion Buff = (InterNetBuffMajorVersion)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffMajorVersion existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteMajorVersion",
				pkey );
		}
					schema.getTableMinorVersion().deleteMinorVersionByMajorVerIdx( Authorization,
						existing.getRequiredId() );
		InterNetBuffMajorVersionByTenantIdxKey keyTenantIdx = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffMajorVersionBySubProjectIdxKey keySubProjectIdx = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		keySubProjectIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );

		InterNetBuffMajorVersionByNameIdxKey keyNameIdx = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffMajorVersion > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictBySubProjectIdx.get( keySubProjectIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteMajorVersionByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffMajorVersion cur;
		LinkedList<InterNetBuffMajorVersion> matchSet = new LinkedList<InterNetBuffMajorVersion>();
		Iterator<InterNetBuffMajorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMajorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMajorVersion)(schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMajorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMajorVersionByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		InterNetBuffMajorVersionByTenantIdxKey key = (InterNetBuffMajorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteMajorVersionByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteMajorVersionByTenantIdx( ISecureAuthorization Authorization,
		IInterNetMajorVersionByTenantIdxKey argKey )
	{
		InterNetBuffMajorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMajorVersion> matchSet = new LinkedList<InterNetBuffMajorVersion>();
		Iterator<InterNetBuffMajorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMajorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMajorVersion)(schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMajorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMajorVersionBySubProjectIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argSubProjectId )
	{
		InterNetBuffMajorVersionBySubProjectIdxKey key = (InterNetBuffMajorVersionBySubProjectIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		key.setRequiredSubProjectId( argSubProjectId );
		deleteMajorVersionBySubProjectIdx( Authorization, key );
	}

	@Override
	public void deleteMajorVersionBySubProjectIdx( ISecureAuthorization Authorization,
		IInterNetMajorVersionBySubProjectIdxKey argKey )
	{
		InterNetBuffMajorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMajorVersion> matchSet = new LinkedList<InterNetBuffMajorVersion>();
		Iterator<InterNetBuffMajorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMajorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMajorVersion)(schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMajorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMajorVersionByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argSubProjectId,
		String argName )
	{
		InterNetBuffMajorVersionByNameIdxKey key = (InterNetBuffMajorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMajorVersion().newByNameIdxKey();
		key.setRequiredSubProjectId( argSubProjectId );
		key.setRequiredName( argName );
		deleteMajorVersionByNameIdx( Authorization, key );
	}

	@Override
	public void deleteMajorVersionByNameIdx( ISecureAuthorization Authorization,
		IInterNetMajorVersionByNameIdxKey argKey )
	{
		InterNetBuffMajorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMajorVersion> matchSet = new LinkedList<InterNetBuffMajorVersion>();
		Iterator<InterNetBuffMajorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMajorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMajorVersion)(schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMajorVersion( Authorization, cur );
		}
	}
}
